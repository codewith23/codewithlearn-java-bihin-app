package com.example.bihin.domain;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

// 期間の重なり判定だけを確かめる（備品と利用者は使わないので null）
class ReservationTest {

    // 10/10〜10/12 の予約
    Reservation reservation = new Reservation(null, null,
            LocalDate.of(2026, 10, 10), LocalDate.of(2026, 10, 12));

    @Test
    void 期間の一部が重なれば重なりと判定する() {
        assertTrue(reservation.overlaps(LocalDate.of(2026, 10, 12), LocalDate.of(2026, 10, 15)));
        assertTrue(reservation.overlaps(LocalDate.of(2026, 10, 8), LocalDate.of(2026, 10, 10)));
    }

    @Test
    void 内側にすっぽり入る期間も外側を包む期間も重なりと判定する() {
        assertTrue(reservation.overlaps(LocalDate.of(2026, 10, 11), LocalDate.of(2026, 10, 11)));
        assertTrue(reservation.overlaps(LocalDate.of(2026, 10, 1), LocalDate.of(2026, 10, 31)));
    }

    @Test
    void 前日までと翌日からは重ならない() {
        assertFalse(reservation.overlaps(LocalDate.of(2026, 10, 7), LocalDate.of(2026, 10, 9)));
        assertFalse(reservation.overlaps(LocalDate.of(2026, 10, 13), LocalDate.of(2026, 10, 14)));
    }

}
