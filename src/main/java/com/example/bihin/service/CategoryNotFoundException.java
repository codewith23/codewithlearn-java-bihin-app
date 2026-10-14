package com.example.bihin.service;

// 登録・編集で、無い番号のカテゴリが送られてきたときに投げる（画面の選択肢からは起きない。要求を直接送ったときや、開いている間にカテゴリが消されたとき）
public class CategoryNotFoundException extends RuntimeException {

	public CategoryNotFoundException() {
		super("選んだカテゴリが見つかりません。カテゴリを選び直してください");
	}

}
