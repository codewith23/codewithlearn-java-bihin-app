package com.example.bihin.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import com.example.bihin.domain.AdminUser;
import com.example.bihin.domain.Item;
import com.example.bihin.domain.ItemStatus;
import com.example.bihin.domain.Loan;
import com.example.bihin.domain.Reservation;
import com.example.bihin.domain.ReservationStatus;
import com.example.bihin.domain.User;
import com.example.bihin.repository.ItemRepository;
import com.example.bihin.repository.LoanRepository;
import com.example.bihin.repository.ReservationRepository;
import com.example.bihin.repository.UserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// 貸出と返却のルールを確かめる。今日は 2026/10/07 に固定
class LoanServiceTest {

    static final LocalDate TODAY = LocalDate.of(2026, 10, 7);

    ItemRepository items = new ItemRepository();
    UserRepository users = new UserRepository();
    LoanRepository loans = new LoanRepository();
    ReservationRepository reservations = new ReservationRepository();
    LoanService loanService =
            new LoanService(loans, items, users, reservations);

    Item item;
    User sato;
    User tanaka;
    User admin;

    // 各テストの前に毎回動く。テストごとに、新しい備品と利用者で始める
    @BeforeEach
    void setUp() {
        item = items.save(new Item("三脚", "撮影機材", 8000, ItemStatus.AVAILABLE));
        sato = users.save(new User("sato", "佐藤"));
        tanaka = users.save(new User("tanaka", "田中"));
        admin = users.save(new AdminUser("admin", "管理者"));
    }

    // ---- ルール1: 借りられるのは、利用可能な備品だけ ----

    @Test
    void 利用可能な備品を借りると貸出中になり貸出が作られる() {
        Loan loan = loanService.borrow(item.getId(), sato.getId(), TODAY.plusDays(3), TODAY);

        assertEquals(ItemStatus.ON_LOAN, item.getStatus());
        assertNotNull(loan.getId());
        assertEquals(TODAY, loan.getLoanedAt());
        assertEquals(TODAY.plusDays(3), loan.getDueDate());
        assertFalse(loan.isReturned());
    }

    @Test
    void 貸出中の備品は借りられない() {
        item.setStatus(ItemStatus.ON_LOAN);

        ItemNotAvailableException e = assertThrows(
                ItemNotAvailableException.class,
                () -> loanService.borrow(item.getId(), sato.getId(), null, TODAY));

        assertEquals("この備品は貸出中のため借りられません", e.getMessage());
    }

    @Test
    void 廃棄済みの備品は借りられない() {
        item.setStatus(ItemStatus.RETIRED);

        ItemNotAvailableException e = assertThrows(
                ItemNotAvailableException.class,
                () -> loanService.borrow(item.getId(), sato.getId(), null, TODAY));

        assertEquals("廃棄済みの備品は借りられません", e.getMessage());
    }

    @Test
    void 返却期限を省くと7日後になる() {
        Loan loan = loanService.borrow(item.getId(), sato.getId(), null, TODAY);

        assertEquals(LocalDate.of(2026, 10, 14), loan.getDueDate());
        assertEquals(LocalDate.of(2026, 10, 14), loanService.defaultDueDate(TODAY));
    }

    // ---- ルール2: 他人の予約と重なる期間は借りられない。自分の予約なら借りられる ----

    @Test
    void 他人の予約と重なる期間は借りられない() {
        // 田中さんの予約 10/10〜10/12。佐藤さんが期限を省いて借りると 10/07〜10/14
        reservations.save(new Reservation(item, tanaka, TODAY.plusDays(3), TODAY.plusDays(5)));

        ItemReservedException e = assertThrows(
                ItemReservedException.class,
                () -> loanService.borrow(item.getId(), sato.getId(), null, TODAY));

        assertEquals("ほかの人の予約（2026/10/10〜2026/10/12）と重なるため借りられません", e.getMessage());
        assertEquals(ItemStatus.AVAILABLE, item.getStatus());
    }

    @Test
    void 他人の予約が始まる前日までなら借りられる() {
        Reservation r = reservations.save(new Reservation(item, tanaka, TODAY.plusDays(3), TODAY.plusDays(5)));

        Loan loan = loanService.borrow(item.getId(), sato.getId(), TODAY.plusDays(2), TODAY);

        assertEquals(LocalDate.of(2026, 10, 9), loan.getDueDate());
        assertEquals(ReservationStatus.ACTIVE, r.getStatus());
    }

    @Test
    void 自分の予約と重なるときは借りられて予約は貸出済みになる() {
        Reservation mine = reservations.save(new Reservation(item, sato, TODAY, TODAY.plusDays(2)));

        loanService.borrow(item.getId(), sato.getId(), TODAY.plusDays(2), TODAY);

        assertEquals(ItemStatus.ON_LOAN, item.getStatus());
        assertEquals(ReservationStatus.FULFILLED, mine.getStatus());
    }

    @Test
    void 取り消された予約は貸出を止めない() {
        Reservation r = reservations.save(new Reservation(item, tanaka, TODAY.plusDays(3), TODAY.plusDays(5)));
        r.setStatus(ReservationStatus.CANCELLED);

        loanService.borrow(item.getId(), sato.getId(), null, TODAY);

        assertEquals(ItemStatus.ON_LOAN, item.getStatus());
    }

    // ---- ルール4: 返却は借りた本人か管理者だけ。二重に返却はできない ----

    @Test
    void 返却すると利用可能に戻り返却日が入る() {
        Loan loan = loanService.borrow(item.getId(), sato.getId(), null, TODAY);

        loanService.giveBack(loan.getId(), sato, TODAY.plusDays(1));

        assertEquals(ItemStatus.AVAILABLE, item.getStatus());
        assertEquals(LocalDate.of(2026, 10, 8), loan.getReturnedAt());
        assertTrue(loan.isReturned());
    }

    @Test
    void 二重に返却はできない() {
        Loan loan = loanService.borrow(item.getId(), sato.getId(), null, TODAY);
        loanService.giveBack(loan.getId(), sato, TODAY);

        LoanAlreadyReturnedException e = assertThrows(
                LoanAlreadyReturnedException.class,
                () -> loanService.giveBack(loan.getId(), sato, TODAY));

        assertEquals("この貸出はすでに返却されています", e.getMessage());
    }

    @Test
    void 他人が借りた備品は返却できない() {
        Loan loan = loanService.borrow(item.getId(), sato.getId(), null, TODAY);

        ReturnNotAllowedException e = assertThrows(
                ReturnNotAllowedException.class,
                () -> loanService.giveBack(loan.getId(), tanaka, TODAY));

        assertEquals("自分が借りた備品だけ返却できます", e.getMessage());
        assertEquals(ItemStatus.ON_LOAN, item.getStatus());
        assertFalse(loan.isReturned());
    }

    @Test
    void 管理者は他人が借りた備品を返却できる() {
        Loan loan = loanService.borrow(item.getId(), sato.getId(), null, TODAY);

        loanService.giveBack(loan.getId(), admin, TODAY);

        assertEquals(ItemStatus.AVAILABLE, item.getStatus());
        assertTrue(loan.isReturned());
    }

}
