package com.example.bihin.service;

import java.time.format.DateTimeFormatter;

import com.example.bihin.domain.Reservation;

// 借りようとした期間に、ほかの人の予約が入っているときに投げる
public class ItemReservedException extends RuntimeException {

    public ItemReservedException(Reservation reservation) {
        super(messageFor(reservation));
    }

    private static String messageFor(Reservation r) {
        DateTimeFormatter f =
                DateTimeFormatter.ofPattern("yyyy/MM/dd");
        return "ほかの人の予約（"
                + r.getStartDate().format(f) + "〜"
                + r.getEndDate().format(f)
                + "）と重なるため借りられません";
    }

}
