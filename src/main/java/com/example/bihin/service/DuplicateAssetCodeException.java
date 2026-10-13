package com.example.bihin.service;

// すでに使われている管理番号で登録・編集しようとしたときに投げる
public class DuplicateAssetCodeException extends RuntimeException {

	public DuplicateAssetCodeException(String assetCode) {
		super("管理番号 " + assetCode + " はすでに使われています");
	}

}
