package com.example.bihin.service;

// 同じ備品の「予約中」の予約と期間が重なるときに投げる
public class ReservationOverlapException extends RuntimeException {

    public ReservationOverlapException() {
        super("この期間はすでに予約が入っています");
    }

}
