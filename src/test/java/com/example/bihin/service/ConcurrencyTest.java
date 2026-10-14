package com.example.bihin.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import com.example.bihin.FixedClockConfig;
import com.example.bihin.domain.AppUser;
import com.example.bihin.domain.Item;
import com.example.bihin.domain.ItemStatus;
import com.example.bihin.repository.AppUserRepository;
import com.example.bihin.repository.CategoryRepository;
import com.example.bihin.repository.ItemRepository;
import com.example.bihin.repository.LoanRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.context.annotation.Import;
import org.springframework.orm.ObjectOptimisticLockingFailureException;

// トランザクションと同時更新。このクラスには @Transactional を付けない
// （付けるとテスト全体が1つのトランザクションになり、「別々の人の操作」を再現できない）
@SpringBootTest
@Import(FixedClockConfig.class)
class ConcurrencyTest {

	static final LocalDate TODAY = LocalDate.of(2026, 10, 7);

	static int serial = 0;

	@Autowired
	LoanService loanService;

	@Autowired
	ReservationService reservationService;

	@Autowired
	ItemRepository items;

	@Autowired
	LoanRepository loans;

	@Autowired
	CategoryRepository categories;

	@Autowired
	AppUserRepository users;

	Item item;

	AppUser sato;

	AppUser tanaka;

	@BeforeEach
	void setUp() {
		// 巻き戻されないので、テストごとに違う管理番号の備品を作る
		serial++;
		item = items.save(new Item("同時更新のテスト" + serial, "CONC-" + serial, categories.findAll().get(0)));
		sato = users.findByUsername("sato").orElseThrow();
		tanaka = users.findByUsername("tanaka").orElseThrow();
	}

	@Test
	void 保存するたびに版番号が進む() {
		assertThat(item.getVersion()).isEqualTo(0L);

		loanService.borrow(item.getId(), sato.getId(), null);

		assertThat(items.findById(item.getId()).orElseThrow().getVersion()).isEqualTo(1L);
	}

	@Test
	void 古い版を読んだままの更新は失敗する() {
		// 2人が同じ備品を読む（どちらも版 0）
		Item readBySato = items.findById(item.getId()).orElseThrow();
		Item readByTanaka = items.findById(item.getId()).orElseThrow();

		// 佐藤さんが先に更新する（版 0 → 1）
		readBySato.setStatus(ItemStatus.ON_LOAN);
		items.saveAndFlush(readBySato);

		// 田中さんの手元は版 0 のまま。UPDATE … WHERE version = 0 は1行も当たらず、例外になる
		readByTanaka.setStatus(ItemStatus.ON_LOAN);
		assertThatThrownBy(() -> items.saveAndFlush(readByTanaka))
			.isInstanceOf(ObjectOptimisticLockingFailureException.class);
	}

	@Test
	void 途中で例外が出たら状態の変更も巻き戻る() {
		// 存在しない利用者で借りる。borrow は状態を貸出中に変えたあと、利用者を探すところで例外になる
		assertThatThrownBy(() -> loanService.borrow(item.getId(), 999999L, null))
			.isInstanceOf(NoSuchElementException.class);

		assertThat(items.findById(item.getId()).orElseThrow().getStatus()).isEqualTo(ItemStatus.AVAILABLE);
		assertThat(loans.countByItemIdAndReturnedAtIsNull(item.getId())).isZero();
	}

	@Test
	void 十二人が同時に借りても貸出は一件だけ() throws Exception {
		List<Boolean> results = runTogether(12, i -> {
			Long userId = (i % 2 == 0) ? sato.getId() : tanaka.getId();
			loanService.borrow(item.getId(), userId, null);
		});

		assertThat(results).filteredOn(ok -> ok).hasSize(1);
		assertThat(loans.countByItemIdAndReturnedAtIsNull(item.getId())).isEqualTo(1);
		assertThat(items.findById(item.getId()).orElseThrow().getStatus()).isEqualTo(ItemStatus.ON_LOAN);
	}

	// 予約は備品の行を書き換えないが、版番号は進める（同時の予約・貸出とぶつかるようにするため）
	@Test
	void 予約すると備品の版番号が一つ進む() {
		Long before = items.findById(item.getId()).orElseThrow().getVersion();

		reservationService.reserve(item.getId(), sato.getId(), TODAY.plusDays(3), TODAY.plusDays(5));

		assertThat(items.findById(item.getId()).orElseThrow().getVersion()).isEqualTo(before + 1);
	}

	// 断った予約は何も変えない。Hibernate の警告（HHH90010101）もログに残さない
	@Test
	@ExtendWith(OutputCaptureExtension.class)
	void 重なりで断った予約は版番号を進めず警告のログも残さない(CapturedOutput output) {
		reservationService.reserve(item.getId(), sato.getId(), TODAY.plusDays(3), TODAY.plusDays(5));
		Long before = items.findById(item.getId()).orElseThrow().getVersion();

		assertThatThrownBy(() -> reservationService.reserve(item.getId(), tanaka.getId(), TODAY.plusDays(5),
				TODAY.plusDays(8)))
			.isInstanceOf(ReservationOverlapException.class);

		assertThat(items.findById(item.getId()).orElseThrow().getVersion()).isEqualTo(before);
		assertThat(output.getOut()).doesNotContain("HHH90010101");
	}

	@Test
	void 十二人が同時に同じ期間を予約しても予約は一件だけ() throws Exception {
		List<Boolean> results = runTogether(12, i -> {
			Long userId = (i % 2 == 0) ? sato.getId() : tanaka.getId();
			reservationService.reserve(item.getId(), userId, TODAY.plusDays(3), TODAY.plusDays(5));
		});

		assertThat(results).filteredOn(ok -> ok).hasSize(1);
		assertThat(reservationService.activeOf(item.getId())).hasSize(1);
	}

	interface Action {

		void run(int i);

	}

	// n 本のスレッドを用意し、合図（latch）で一斉に実行する。成功したら true、例外で終わったら false
	List<Boolean> runTogether(int n, Action action) throws Exception {
		ExecutorService pool = Executors.newFixedThreadPool(n);
		CountDownLatch start = new CountDownLatch(1);
		List<Future<Boolean>> futures = new ArrayList<>();
		for (int i = 0; i < n; i++) {
			int index = i;
			Callable<Boolean> task = () -> {
				start.await();
				try {
					action.run(index);
					return true;
				} catch (RuntimeException e) {
					// 負けた側: 「貸出中」「予約が入っています」か、楽観ロックの失敗
					return false;
				}
			};
			futures.add(pool.submit(task));
		}
		start.countDown();
		List<Boolean> results = new ArrayList<>();
		for (Future<Boolean> f : futures) {
			results.add(f.get());
		}
		pool.shutdown();
		return results;
	}

}
