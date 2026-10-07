package com.example.bihin.domain;

// 備品の状態。DB には名前（AVAILABLE など）の文字列で保存する
public enum ItemStatus {

	AVAILABLE("利用可能"),
	ON_LOAN("貸出中"),
	RETIRED("廃棄");

	private final String label;

	ItemStatus(String label) {
		this.label = label;
	}

	public String label() {
		return label;
	}

}
