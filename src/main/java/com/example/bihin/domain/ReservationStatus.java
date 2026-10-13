package com.example.bihin.domain;

// 予約の状態。DB には名前（ACTIVE など）の文字列で保存する
public enum ReservationStatus {

	ACTIVE("予約中"),
	FULFILLED("貸出済み"),
	CANCELLED("取消");

	private final String label;

	ReservationStatus(String label) {
		this.label = label;
	}

	public String label() {
		return label;
	}

}
