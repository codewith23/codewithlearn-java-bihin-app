package com.example.bihin.repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.example.bihin.domain.Reservation;

// 予約の記録の置き場所。条件で探すので、List に入れる
public class ReservationRepository {

    private List<Reservation> store = new ArrayList<>();
    private long nextId = 1;

    public Reservation save(Reservation reservation) {
        if (reservation.getId() == null) {
            reservation.setId(nextId);
            nextId++;
            store.add(reservation);
        }
        return reservation;
    }

    // その備品の「予約中」の予約のうち、期間（from〜to）と重なるもの。開始日の早い順
    public List<Reservation> findActiveOverlapping(
            Long itemId, LocalDate from, LocalDate to) {
        return store.stream()
                .filter(r -> r.getItem().getId().equals(itemId))
                .filter(r -> r.isActive())
                .filter(r -> r.overlaps(from, to))
                .sorted(Comparator.comparing(Reservation::getStartDate))
                .toList();
    }

}
