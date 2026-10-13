package com.example.bihin.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDate;

import com.example.bihin.domain.Item;
import com.example.bihin.domain.ItemStatus;
import com.example.bihin.domain.Reservation;
import com.example.bihin.domain.ReservationStatus;
import com.example.bihin.domain.User;
import com.example.bihin.repository.ItemRepository;
import com.example.bihin.repository.ReservationRepository;
import com.example.bihin.repository.UserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// 予約のルールを確かめる。今日は 2026/10/07 に固定
class ReservationServiceTest {

    static final LocalDate TODAY = LocalDate.of(2026, 10, 7);

    ItemRepository items = new ItemRepository();
    UserRepository users = new UserRepository();
    ReservationRepository reservations = new ReservationRepository();
    ReservationService reservationService =
            new ReservationService(reservations, items, users);

    Item item;
    User sato;
    User tanaka;

    @BeforeEach
    void setUp() {
        item = items.save(new Item("三脚", "撮影機材", 8000, ItemStatus.AVAILABLE));
        sato = users.save(new User("sato", "佐藤"));
        tanaka = users.save(new User("tanaka", "田中"));
    }

    @Test
    void 予約すると予約中の記録が作られる() {
        Reservation r = reservationService.reserve(item.getId(), sato.getId(),
                TODAY.plusDays(3), TODAY.plusDays(5), TODAY);

        assertNotNull(r.getId());
        assertEquals(ReservationStatus.ACTIVE, r.getStatus());
        assertEquals(LocalDate.of(2026, 10, 10), r.getStartDate());
        assertEquals(LocalDate.of(2026, 10, 12), r.getEndDate());
    }

    // ---- ルール3: 同じ備品の「予約中」の予約どうしは、期間が重ならない ----

    @Test
    void 期間が重なる予約はできない() {
        reservationService.reserve(item.getId(), sato.getId(),
                TODAY.plusDays(3), TODAY.plusDays(5), TODAY);

        // 5日後は佐藤さんの予約の最終日。1日でも重なれば止める
        ReservationOverlapException e = assertThrows(
                ReservationOverlapException.class,
                () -> reservationService.reserve(item.getId(), tanaka.getId(),
                        TODAY.plusDays(5), TODAY.plusDays(8), TODAY));

        assertEquals("この期間はすでに予約が入っています", e.getMessage());
    }

    @Test
    void 自分の予約どうしでも重なれば予約できない() {
        reservationService.reserve(item.getId(), sato.getId(),
                TODAY.plusDays(3), TODAY.plusDays(5), TODAY);

        assertThrows(
                ReservationOverlapException.class,
                () -> reservationService.reserve(item.getId(), sato.getId(),
                        TODAY.plusDays(4), TODAY.plusDays(4), TODAY));
    }

    @Test
    void 前の予約が終わった翌日からなら予約できる() {
        reservationService.reserve(item.getId(), sato.getId(),
                TODAY.plusDays(3), TODAY.plusDays(5), TODAY);

        Reservation next = reservationService.reserve(item.getId(), tanaka.getId(),
                TODAY.plusDays(6), TODAY.plusDays(8), TODAY);

        assertEquals(ReservationStatus.ACTIVE, next.getStatus());
    }

    @Test
    void 取り消した予約の期間は空くのでもう一度予約できる() {
        Reservation first = reservationService.reserve(item.getId(), sato.getId(),
                TODAY.plusDays(3), TODAY.plusDays(5), TODAY);
        first.setStatus(ReservationStatus.CANCELLED);

        Reservation again = reservationService.reserve(item.getId(), tanaka.getId(),
                TODAY.plusDays(3), TODAY.plusDays(5), TODAY);

        assertEquals(ReservationStatus.ACTIVE, again.getStatus());
    }

    @Test
    void 別の備品の予約とは重なっても予約できる() {
        Item other = items.save(new Item("電動ドライバー", "工具", 12000, ItemStatus.AVAILABLE));
        reservationService.reserve(other.getId(), sato.getId(),
                TODAY.plusDays(3), TODAY.plusDays(5), TODAY);

        Reservation r = reservationService.reserve(item.getId(), tanaka.getId(),
                TODAY.plusDays(3), TODAY.plusDays(5), TODAY);

        assertEquals(ReservationStatus.ACTIVE, r.getStatus());
    }

    // ---- 予約そのものが受け付けられない場合 ----

    @Test
    void 終了日が開始日より前の予約はできない() {
        InvalidReservationException e = assertThrows(
                InvalidReservationException.class,
                () -> reservationService.reserve(item.getId(), sato.getId(),
                        TODAY.plusDays(5), TODAY.plusDays(3), TODAY));

        assertEquals("終了日は開始日以降にしてください", e.getMessage());
    }

    @Test
    void 過去の日からの予約はできない() {
        InvalidReservationException e = assertThrows(
                InvalidReservationException.class,
                () -> reservationService.reserve(item.getId(), sato.getId(),
                        TODAY.minusDays(1), TODAY.plusDays(1), TODAY));

        assertEquals("開始日は今日以降にしてください", e.getMessage());
    }

    @Test
    void 廃棄済みの備品は予約できない() {
        item.setStatus(ItemStatus.RETIRED);

        InvalidReservationException e = assertThrows(
                InvalidReservationException.class,
                () -> reservationService.reserve(item.getId(), sato.getId(), TODAY, TODAY, TODAY));

        assertEquals("廃棄済みの備品は予約できません", e.getMessage());
    }

    @Test
    void 貸出中の備品でも先の期間は予約できる() {
        item.setStatus(ItemStatus.ON_LOAN);

        Reservation r = reservationService.reserve(item.getId(), tanaka.getId(),
                TODAY.plusDays(10), TODAY.plusDays(12), TODAY);

        assertEquals(ReservationStatus.ACTIVE, r.getStatus());
    }

}
