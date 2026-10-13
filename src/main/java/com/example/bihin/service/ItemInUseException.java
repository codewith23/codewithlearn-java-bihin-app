package com.example.bihin.service;

// 貸出や予約の記録がある備品を削除しようとしたときに投げる
public class ItemInUseException extends RuntimeException {

	public ItemInUseException() {
		super("貸出や予約の記録がある備品は削除できません。使わなくなった備品は、編集で状態を「廃棄」にしてください");
	}

}
