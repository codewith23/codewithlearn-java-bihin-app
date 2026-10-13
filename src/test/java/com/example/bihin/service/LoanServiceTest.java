package com.example.bihin.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.LocalDate;

import com.example.bihin.FixedClockConfig;
import com.example.bihin.domain.AppUser;
import com.example.bihin.domain.Category;
import com.example.bihin.domain.Item;
import com.example.bihin.domain.ItemStatus;
import com.example.bihin.domain.Loan;
import com.example.bihin.domain.Reservation;
import com.example.bihin.domain.ReservationStatus;
import com.example.bihin.repository.AppUserRepository;
import com.example.bihin.repository.CategoryRepository;
import com.example.bihin.repository.ItemRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.transaction.annotation.Transactional;

// 本物の Service と H2 で、貸出と返却のルールを確かめる。今日は 2026/10/07 に固定
@SpringBootTest
@Import(FixedClockConfig.class)
@Transactional
class LoanServiceTest {

	static final LocalDate TODAY = LocalDate.of(2026, 10, 7);

	@Autowired
	LoanService loanService;

	@Autowired
	ReservationService reservationService;

	@Autowired
	ItemRepository items;

	@Autowired
	CategoryRepository categories;

	@Autowired
	AppUserRepository users;

	Item item;

	AppUser sato;

	AppUser tanaka;

	@BeforeEach
	void setUp() {
		Category tool = categories.save(new Category("テスト用"));
		item = items.save(new Item("テスト備品", "TEST-001", tool));
		sato = users.findAll().get(1);
		tanaka = users.findAll().get(2);
	}

	@Test
	void 利用可能な備品を借りると貸出中になり貸出が作られる() {
		Loan loan = loanService.borrow(item.getId(), sato.getId(), TODAY.plusDays(3));

		assertThat(item.getStatus()).isEqualTo(ItemStatus.ON_LOAN);
		assertThat(loan.getId()).isNotNull();
		assertThat(loan.getLoanedAt()).isEqualTo(TODAY);
		assertThat(loan.getDueDate()).isEqualTo(TODAY.plusDays(3));
		assertThat(loan.isReturned()).isFalse();
	}

	@Test
	void 貸出中の備品は借りられない() {
		item.setStatus(ItemStatus.ON_LOAN);

		assertThatThrownBy(() -> loanService.borrow(item.getId(), sato.getId(), null))
			.isInstanceOf(ItemNotAvailableException.class)
			.hasMessage("この備品は貸出中のため借りられません");
	}

	@Test
	void 廃棄済みの備品は借りられない() {
		item.setStatus(ItemStatus.RETIRED);

		assertThatThrownBy(() -> loanService.borrow(item.getId(), sato.getId(), null))
			.isInstanceOf(ItemNotAvailableException.class)
			.hasMessage("廃棄済みの備品は借りられません");
	}

	@Test
	void 返却すると利用可能に戻り返却日が入る() {
		Loan loan = loanService.borrow(item.getId(), sato.getId(), null);

		loanService.giveBack(loan.getId(), sato);

		assertThat(item.getStatus()).isEqualTo(ItemStatus.AVAILABLE);
		assertThat(loan.getReturnedAt()).isEqualTo(TODAY);
		assertThat(loan.isReturned()).isTrue();
	}

	@Test
	void 二重に返却はできない() {
		Loan loan = loanService.borrow(item.getId(), sato.getId(), null);
		loanService.giveBack(loan.getId(), sato);

		assertThatThrownBy(() -> loanService.giveBack(loan.getId(), sato))
			.isInstanceOf(LoanAlreadyReturnedException.class)
			.hasMessage("この貸出はすでに返却されています");
	}

	@Test
	void 返却期限を省くと7日後になる() {
		Loan loan = loanService.borrow(item.getId(), sato.getId(), null);

		assertThat(loan.getDueDate()).isEqualTo(LocalDate.of(2026, 10, 14));
		assertThat(loanService.defaultDueDate()).isEqualTo(LocalDate.of(2026, 10, 14));
	}

	@Test
	void 延滞は期限の翌日からで返却済みなら延滞ではない() {
		Loan loan = new Loan(item, sato, TODAY, TODAY.plusDays(7));
		LocalDate due = loan.getDueDate();

		assertThat(loan.isOverdue(due)).isFalse();
		assertThat(loan.isOverdue(due.plusDays(1))).isTrue();

		loan.setReturnedAt(due.plusDays(1));
		assertThat(loan.isOverdue(due.plusDays(1))).isFalse();
	}

	@Test
	void 他人の予約と重なる期間では借りられない() {
		// 田中さんが 10/10〜10/12 を予約している
		reservationService.reserve(item.getId(), tanaka.getId(), TODAY.plusDays(3), TODAY.plusDays(5));

		// 佐藤さんが今日（10/07）から 10/14 まで借りようとする
		assertThatThrownBy(() -> loanService.borrow(item.getId(), sato.getId(), TODAY.plusDays(7)))
			.isInstanceOf(ItemReservedException.class)
			.hasMessage("ほかの人の予約（2026/10/10〜2026/10/12）と重なるため借りられません");
		assertThat(item.getStatus()).isEqualTo(ItemStatus.AVAILABLE);
	}

	@Test
	void 他人の予約より前に返す期限なら借りられる() {
		reservationService.reserve(item.getId(), tanaka.getId(), TODAY.plusDays(3), TODAY.plusDays(5));

		// 返却期限を予約の前日（10/09）にする
		Loan loan = loanService.borrow(item.getId(), sato.getId(), TODAY.plusDays(2));

		assertThat(loan.getId()).isNotNull();
		assertThat(item.getStatus()).isEqualTo(ItemStatus.ON_LOAN);
	}

	@Test
	void 自分の予約と重なる期間なら借りられ予約は貸出済みになる() {
		Reservation mine = reservationService.reserve(item.getId(), sato.getId(), TODAY, TODAY.plusDays(2));

		Loan loan = loanService.borrow(item.getId(), sato.getId(), TODAY.plusDays(2));

		assertThat(loan.getId()).isNotNull();
		assertThat(mine.getStatus()).isEqualTo(ReservationStatus.FULFILLED);
		assertThat(reservationService.activeOf(item.getId())).isEmpty();
	}

	@Test
	void 返却期限が今日より前では借りられない() {
		assertThatThrownBy(() -> loanService.borrow(item.getId(), sato.getId(), TODAY.minusDays(1)))
			.isInstanceOf(InvalidDueDateException.class)
			.hasMessage("返却期限は今日以降にしてください");
		assertThat(item.getStatus()).isEqualTo(ItemStatus.AVAILABLE);
	}

	@Test
	void 返却期限が今日なら借りられる() {
		Loan loan = loanService.borrow(item.getId(), sato.getId(), TODAY);

		assertThat(loan.getDueDate()).isEqualTo(TODAY);
	}

	@Test
	void 返却期限を過去の日にしても他人の予約はすり抜けられない() {
		// 田中さんが明日〜3日後を予約している
		reservationService.reserve(item.getId(), tanaka.getId(), TODAY.plusDays(1), TODAY.plusDays(3));

		// 期限を過去の日にすると「今日〜返却期限」が逆転する。以前はここで借りられてしまった
		assertThatThrownBy(() -> loanService.borrow(item.getId(), sato.getId(), LocalDate.of(2020, 1, 1)))
			.isInstanceOf(InvalidDueDateException.class);
		assertThat(item.getStatus()).isEqualTo(ItemStatus.AVAILABLE);
		assertThat(reservationService.activeOf(item.getId())).hasSize(1);
	}

}
