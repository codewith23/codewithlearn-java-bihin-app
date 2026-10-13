package com.example.bihin.service;

// 管理者が自分自身の権限を変えようとしたときに投げる
public class OwnRoleChangeException extends RuntimeException {

	public OwnRoleChangeException() {
		super("自分自身の権限は変えられません");
	}

}
