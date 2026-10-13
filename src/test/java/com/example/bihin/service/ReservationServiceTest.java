package com.example.bihin.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.LocalDate;

import com.example.bihin.FixedClockConfig;
import com.example.bihin.domain.AppUser;
import com.example.bihin.domain.Category;
import com.example.bihin.domain.Item;
import com.example.bihin.domain.ItemStatus;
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

// 本物の Service と H2 で、予約のルールを確かめる。今日は 2026/10/07 に固定
@SpringBootTest
@Import(FixedClockConfig.class)
@Transactional
class ReservationServiceTest {

	static final LocalDate TODAY = LocalDate.of(2026, 10, 7);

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
		Category category = categories.save(new Category("テスト用"));
		item = items.save(new Item("テスト備品", "TEST-001", category));
		sato = users.findAll().get(1);
		tanaka = users.findAll().get(2);
	}

	@Test
	void 予約すると予約中の記録が作られる() {
		Reservation r = reservationService.reserve(item.getId(), sato.getId(), TODAY.plusDays(3), TODAY.plusDays(5));

		assertThat(r.getId()).isNotNull();
		assertThat(r.getStatus()).isEqualTo(ReservationStatus.ACTIVE);
		assertThat(reservationService.activeOf(item.getId())).hasSize(1);
	}

	@Test
	void 期間が重なる予約はできない() {
		reservationService.reserve(item.getId(), sato.getId(), TODAY.plusDays(3), TODAY.plusDays(5));

		// 5日後は佐藤さんの予約の最終日。1日でも重なれば止める
		assertThatThrownBy(
				() -> reservationService.reserve(item.getId(), tanaka.getId(), TODAY.plusDays(5), TODAY.plusDays(8)))
			.isInstanceOf(ReservationOverlapException.class)
			.hasMessage("この期間はすでに予約が入っています");
	}

	@Test
	void 自分の予約どうしでも重なれば予約できない() {
		reservationService.reserve(item.getId(), sato.getId(), TODAY.plusDays(3), TODAY.plusDays(5));

		assertThatThrownBy(
				() -> reservationService.reserve(item.getId(), sato.getId(), TODAY.plusDays(4), TODAY.plusDays(4)))
			.isInstanceOf(ReservationOverlapException.class);
	}

	@Test
	void 前の予約が終わった翌日からなら予約できる() {
		reservationService.reserve(item.getId(), sato.getId(), TODAY.plusDays(3), TODAY.plusDays(5));

		Reservation next = reservationService.reserve(item.getId(), tanaka.getId(), TODAY.plusDays(6),
				TODAY.plusDays(8));

		assertThat(next.getId()).isNotNull();
		assertThat(reservationService.activeOf(item.getId())).hasSize(2);
	}

	@Test
	void 取り消した予約の期間は空くのでもう一度予約できる() {
		Reservation first = reservationService.reserve(item.getId(), sato.getId(), TODAY.plusDays(3),
				TODAY.plusDays(5));

		reservationService.cancel(first.getId(), sato);

		assertThat(first.getStatus()).isEqualTo(ReservationStatus.CANCELLED);
		Reservation again = reservationService.reserve(item.getId(), tanaka.getId(), TODAY.plusDays(3),
				TODAY.plusDays(5));
		assertThat(again.getStatus()).isEqualTo(ReservationStatus.ACTIVE);
	}

	@Test
	void 取り消した予約はもう一度取り消せない() {
		Reservation r = reservationService.reserve(item.getId(), sato.getId(), TODAY, TODAY);
		reservationService.cancel(r.getId(), sato);

		assertThatThrownBy(() -> reservationService.cancel(r.getId(), sato))
			.isInstanceOf(InvalidReservationException.class)
			.hasMessage("この予約はすでに取消になっています");
	}

	@Test
	void 終了日が開始日より前の予約はできない() {
		assertThatThrownBy(
				() -> reservationService.reserve(item.getId(), sato.getId(), TODAY.plusDays(5), TODAY.plusDays(3)))
			.isInstanceOf(InvalidReservationException.class)
			.hasMessage("終了日は開始日以降にしてください");
	}

	@Test
	void 過去の日からの予約はできない() {
		assertThatThrownBy(
				() -> reservationService.reserve(item.getId(), sato.getId(), TODAY.minusDays(1), TODAY.plusDays(1)))
			.isInstanceOf(InvalidReservationException.class)
			.hasMessage("開始日は今日以降にしてください");
	}

	@Test
	void 廃棄済みの備品は予約できない() {
		item.setStatus(ItemStatus.RETIRED);

		assertThatThrownBy(() -> reservationService.reserve(item.getId(), sato.getId(), TODAY, TODAY))
			.isInstanceOf(InvalidReservationException.class)
			.hasMessage("廃棄済みの備品は予約できません");
	}

	@Test
	void 貸出中の備品でも先の期間は予約できる() {
		item.setStatus(ItemStatus.ON_LOAN);

		Reservation r = reservationService.reserve(item.getId(), tanaka.getId(), TODAY.plusDays(10),
				TODAY.plusDays(12));

		assertThat(r.getStatus()).isEqualTo(ReservationStatus.ACTIVE);
	}

}
