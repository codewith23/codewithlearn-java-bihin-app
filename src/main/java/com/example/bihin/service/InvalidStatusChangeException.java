package com.example.bihin.service;

// 登録・編集の画面から、決められた遷移に無い状態の変更をしようとしたときに投げる
public class InvalidStatusChangeException extends RuntimeException {

	public InvalidStatusChangeException(String message) {
		super(message);
	}

}
