package com.example.bihin.service;

import java.time.LocalDate;
import java.util.List;

import com.example.bihin.domain.Item;
import com.example.bihin.domain.ItemStatus;
import com.example.bihin.domain.Reservation;
import com.example.bihin.domain.User;
import com.example.bihin.repository.ItemRepository;
import com.example.bihin.repository.ReservationRepository;
import com.example.bihin.repository.UserRepository;

// 予約の登録。「同じ備品の予約どうしは期間が重ならない」をここで守る
public class ReservationService {

    private ReservationRepository reservations;
    private ItemRepository items;
    private UserRepository users;

    public ReservationService(ReservationRepository reservations,
            ItemRepository items, UserRepository users) {
        this.reservations = reservations;
        this.items = items;
        this.users = users;
    }

    // 予約する: 日付を確かめる → 備品を確かめる → 重なりを確かめる → 記録を残す
    public Reservation reserve(Long itemId, Long userId,
            LocalDate start, LocalDate end, LocalDate today) {
        checkPeriod(start, end, today);
        Item item = items.findById(itemId).orElseThrow();
        if (item.getStatus() == ItemStatus.RETIRED) {
            throw new InvalidReservationException("廃棄済みの備品は予約できません");
        }
        List<Reservation> overlapping =
                reservations.findActiveOverlapping(itemId, start, end);
        if (!overlapping.isEmpty()) {
            throw new ReservationOverlapException();
        }
        User user = users.findById(userId).orElseThrow();
        return reservations.save(new Reservation(item, user, start, end));
    }

    private void checkPeriod(LocalDate start, LocalDate end, LocalDate today) {
        if (end.isBefore(start)) {
            throw new InvalidReservationException("終了日は開始日以降にしてください");
        }
        if (start.isBefore(today)) {
            throw new InvalidReservationException("開始日は今日以降にしてください");
        }
    }

}
