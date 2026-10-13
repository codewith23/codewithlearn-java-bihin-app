package com.example.bihin.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

// Spring も DB も使わない単体テスト。期間の重なり判定だけを確かめる
class ReservationTest {

	// 10/10〜10/12 の予約
	Reservation reservation = new Reservation(null, null, LocalDate.of(2026, 10, 10), LocalDate.of(2026, 10, 12));

	@Test
	void 期間の一部が重なれば重なりと判定する() {
		assertThat(reservation.overlaps(LocalDate.of(2026, 10, 12), LocalDate.of(2026, 10, 15))).isTrue();
		assertThat(reservation.overlaps(LocalDate.of(2026, 10, 8), LocalDate.of(2026, 10, 10))).isTrue();
	}

	@Test
	void 内側にすっぽり入る期間も外側を包む期間も重なりと判定する() {
		assertThat(reservation.overlaps(LocalDate.of(2026, 10, 11), LocalDate.of(2026, 10, 11))).isTrue();
		assertThat(reservation.overlaps(LocalDate.of(2026, 10, 1), LocalDate.of(2026, 10, 31))).isTrue();
	}

	@Test
	void 前日までと翌日からは重ならない() {
		assertThat(reservation.overlaps(LocalDate.of(2026, 10, 7), LocalDate.of(2026, 10, 9))).isFalse();
		assertThat(reservation.overlaps(LocalDate.of(2026, 10, 13), LocalDate.of(2026, 10, 14))).isFalse();
	}

	@Test
	void 終了日が過ぎた予約中の予約は期間終了になる() {
		assertThat(reservation.isExpired(LocalDate.of(2026, 10, 12))).isFalse();
		assertThat(reservation.isExpired(LocalDate.of(2026, 10, 13))).isTrue();

		reservation.setStatus(ReservationStatus.CANCELLED);
		assertThat(reservation.isExpired(LocalDate.of(2026, 10, 13))).isFalse();
	}

}
