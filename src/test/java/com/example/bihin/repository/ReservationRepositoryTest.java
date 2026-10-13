package com.example.bihin.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import java.util.List;

import com.example.bihin.domain.AppUser;
import com.example.bihin.domain.Category;
import com.example.bihin.domain.Item;
import com.example.bihin.domain.Reservation;
import com.example.bihin.domain.ReservationStatus;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase.Replace;
import org.springframework.test.context.ActiveProfiles;

// @DataJpaTest: JPA の層（Entity・Repository）だけを起動する。各テストは終わると巻き戻される
// @ActiveProfiles("test"): 接続先を application-test.properties で決める
// replace = NONE: 「組み込みの DB に自動で差し替える」既定の動きを止め、設定ファイルの接続先を使う
@DataJpaTest
@ActiveProfiles("test")
@AutoConfigureTestDatabase(replace = Replace.NONE)
class ReservationRepositoryTest {

	static final LocalDate D10 = LocalDate.of(2026, 10, 10);

	@Autowired
	ReservationRepository reservations;

	@Autowired
	ItemRepository items;

	@Autowired
	CategoryRepository categories;

	@Autowired
	AppUserRepository users;

	Item item;

	Item other;

	AppUser sato;

	@BeforeEach
	void setUp() {
		Category category = categories.save(new Category("テスト用カテゴリ"));
		item = items.save(new Item("テスト備品A", "RT-A", category));
		other = items.save(new Item("テスト備品B", "RT-B", category));
		sato = users.save(new AppUser("rt-sato", "佐藤", "USER"));
		// 10/10〜10/12 の予約
		reservations.save(new Reservation(item, sato, D10, D10.plusDays(2)));
	}

	@Test
	void 期間が重なる予約中の予約が見つかる() {
		List<Reservation> found = reservations.findActiveOverlapping(item.getId(), D10.plusDays(2), D10.plusDays(5));

		assertThat(found).hasSize(1);
		assertThat(found.get(0).getUser().getDisplayName()).isEqualTo("佐藤");
	}

	@Test
	void 前日までと翌日からの期間では見つからない() {
		assertThat(reservations.findActiveOverlapping(item.getId(), D10.minusDays(3), D10.minusDays(1))).isEmpty();
		assertThat(reservations.findActiveOverlapping(item.getId(), D10.plusDays(3), D10.plusDays(4))).isEmpty();
	}

	@Test
	void 取り消した予約とほかの備品の予約は対象にならない() {
		Reservation cancelled = reservations.save(new Reservation(item, sato, D10.plusDays(10), D10.plusDays(12)));
		cancelled.setStatus(ReservationStatus.CANCELLED);
		reservations.save(new Reservation(other, sato, D10.plusDays(20), D10.plusDays(22)));

		assertThat(reservations.findActiveOverlapping(item.getId(), D10.plusDays(10), D10.plusDays(12))).isEmpty();
		assertThat(reservations.findActiveOverlapping(item.getId(), D10.plusDays(20), D10.plusDays(22))).isEmpty();
	}

	@Test
	void 備品ごとの予約中の予約は開始日の順に並ぶ() {
		reservations.save(new Reservation(item, sato, D10.minusDays(5), D10.minusDays(4)));

		List<Reservation> found = reservations.findByItemIdAndStatusOrderByStartDate(item.getId(),
				ReservationStatus.ACTIVE);

		assertThat(found).hasSize(2);
		assertThat(found.get(0).getStartDate()).isEqualTo(D10.minusDays(5));
	}

}
