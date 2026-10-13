package com.example.bihin.service;

// 予約そのものが受け付けられないとき（日付の前後が逆、廃棄済みの備品 など）に投げる
public class InvalidReservationException extends RuntimeException {

    public InvalidReservationException(String message) {
        super(message);
    }

}
