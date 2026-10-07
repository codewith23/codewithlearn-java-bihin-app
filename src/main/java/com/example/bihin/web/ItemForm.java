package com.example.bihin.web;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// 画面の入力を受け取るためのクラス（フォームクラス）
public class ItemForm {

	@NotBlank(message = "名前を入力してください")
	@Size(max = 50, message = "名前は50文字以内です")
	private String name;

	@NotBlank(message = "管理番号を入力してください")
	@Size(max = 20, message = "管理番号は20文字以内です")
	private String assetCode;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAssetCode() {
		return assetCode;
	}

	public void setAssetCode(String assetCode) {
		this.assetCode = assetCode;
	}

}
