package com.example.bihin.service;

import java.time.format.DateTimeFormatter;

import com.example.bihin.domain.Reservation;

// 借りようとした期間に、ほかの人の予約が入っているときに投げる
public class ItemReservedException extends RuntimeException {

	private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("yyyy/MM/dd");

	public ItemReservedException(Reservation reservation) {
		super("ほかの人の予約（" + reservation.getStartDate().format(FORMAT) + "〜"
				+ reservation.getEndDate().format(FORMAT) + "）と重なるため借りられません");
	}

}
