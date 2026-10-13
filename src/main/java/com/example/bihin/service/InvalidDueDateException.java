package com.example.bihin.service;

// 返却期限に、今日より前の日を指定して借りようとしたときに投げる
public class InvalidDueDateException extends RuntimeException {

	public InvalidDueDateException() {
		super("返却期限は今日以降にしてください");
	}

}
