package com.example.bihin.service;

import java.time.LocalDate;
import java.util.List;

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

// 貸出と返却。備品の状態の変化（利用可能 ⇄ 貸出中）はここで守る
public class LoanService {

    // 返却期限の既定は、貸出日から7日
    public static final int DEFAULT_LOAN_DAYS = 7;

    private LoanRepository loans;
    private ItemRepository items;
    private UserRepository users;
    private ReservationRepository reservations;

    public LoanService(LoanRepository loans,
            ItemRepository items, UserRepository users,
            ReservationRepository reservations) {
        this.loans = loans;
        this.items = items;
        this.users = users;
        this.reservations = reservations;
    }

    // 借りる: 状態を確かめてから変える。この順番を崩さない
    public Loan borrow(Long itemId, Long userId,
            LocalDate dueDate, LocalDate today) {
        Item item = items.findById(itemId).orElseThrow();
        if (item.getStatus() != ItemStatus.AVAILABLE) {
            throw new ItemNotAvailableException(item);
        }
        LocalDate due = dueOrDefault(dueDate, today);
        // 借りる期間（今日〜返却期限）と重なる予約を確かめる
        List<Reservation> overlapping =
                reservations.findActiveOverlapping(itemId, today, due);
        for (Reservation r : overlapping) {
            if (!r.getUser().getId().equals(userId)) {
                throw new ItemReservedException(r);
            }
        }
        item.setStatus(ItemStatus.ON_LOAN);
        // ここまで来たら、重なっているのは自分の予約だけ。予約どおり借りた
        for (Reservation r : overlapping) {
            r.setStatus(ReservationStatus.FULFILLED);
        }
        User user = users.findById(userId).orElseThrow();
        return loans.save(new Loan(item, user, today, due));
    }

    // 返却期限の指定が無ければ（null なら）、今日から7日
    private LocalDate dueOrDefault(LocalDate dueDate, LocalDate today) {
        if (dueDate != null) {
            return dueDate;
        }
        return defaultDueDate(today);
    }

    // 返す: 本人か管理者かを確かめ、二重返却を止めてから、利用可能に戻す
    public Loan giveBack(Long loanId, User actor, LocalDate today) {
        Loan loan = loans.findById(loanId).orElseThrow();
        boolean mine = loan.getUser().getId().equals(actor.getId());
        if (!mine && !actor.canManageItems()) {
            throw new ReturnNotAllowedException();
        }
        if (loan.isReturned()) {
            throw new LoanAlreadyReturnedException(loan);
        }
        loan.setReturnedAt(today);
        Item item = loan.getItem();
        item.setStatus(ItemStatus.AVAILABLE);
        return loan;
    }

    public LocalDate defaultDueDate(LocalDate today) {
        return today.plusDays(DEFAULT_LOAN_DAYS);
    }

}
