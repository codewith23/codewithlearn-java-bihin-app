package com.example.bihin.service;

// 権限に USER・ADMIN 以外の値が送られてきたときに投げる（画面のボタンからは起きない。要求を直接送ったとき）
public class InvalidRoleException extends RuntimeException {

	public InvalidRoleException() {
		super("権限は USER か ADMIN のどちらかです");
	}

}
