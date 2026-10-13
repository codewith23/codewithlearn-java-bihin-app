package com.example.bihin.domain;

import java.time.LocalDate;

// 予約の記録。「この備品を、この期間（開始日〜終了日）に使いたい」
public class Reservation {

    private Long id;
    private Item item;
    private User user;
    private LocalDate startDate;
    private LocalDate endDate;
    private ReservationStatus status = ReservationStatus.ACTIVE;

    public Reservation(Item item, User user,
            LocalDate startDate, LocalDate endDate) {
        this.item = item;
        this.user = user;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    // 期間（from〜to）と重なるか。開始日も終了日も期間に含める
    public boolean overlaps(LocalDate from, LocalDate to) {
        if (endDate.isBefore(from)) {
            return false;
        }
        if (startDate.isAfter(to)) {
            return false;
        }
        return true;
    }

    public boolean isActive() {
        return status == ReservationStatus.ACTIVE;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Item getItem() {
        return item;
    }

    public User getUser() {
        return user;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ReservationStatus status) {
        this.status = status;
    }

}
