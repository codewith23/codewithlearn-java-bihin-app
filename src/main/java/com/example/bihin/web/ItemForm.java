package com.example.bihin.web;

import com.example.bihin.domain.Item;
import com.example.bihin.domain.ItemStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

// 画面の入力を受け取るためのクラス（フォームクラス）。新規と編集で共用する
public class ItemForm {

	@NotBlank(message = "名前を入力してください")
	@Size(max = 50, message = "名前は50文字以内です")
	private String name;

	@NotBlank(message = "管理番号を入力してください")
	@Size(max = 20, message = "管理番号は20文字以内です")
	private String assetCode;

	@NotNull(message = "カテゴリを選んでください")
	private Long categoryId;

	@NotNull(message = "状態を選んでください")
	private ItemStatus status = ItemStatus.AVAILABLE;

	@Size(max = 500, message = "備考は500文字以内です")
	private String note;

	// 編集画面を開いたときの版番号。隠し項目で送り返し、開いている間にほかの人が更新していないかを確かめる（登録のときは空）
	private Long version;

	public ItemForm() {
	}

	// 編集画面用。既存の備品の値を詰める
	public ItemForm(Item item) {
		this.name = item.getName();
		this.assetCode = item.getAssetCode();
		this.categoryId = item.getCategory().getId();
		this.status = item.getStatus();
		this.note = item.getNote();
		this.version = item.getVersion();
	}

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

	public Long getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(Long categoryId) {
		this.categoryId = categoryId;
	}

	public ItemStatus getStatus() {
		return status;
	}

	public void setStatus(ItemStatus status) {
		this.status = status;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	public Long getVersion() {
		return version;
	}

	public void setVersion(Long version) {
		this.version = version;
	}

}
