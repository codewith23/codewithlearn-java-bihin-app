package com.example.bihin.domain;

// 備品。この回はまだ DB が無いので、ただのクラス
public class Item {

	private Long id;

	private String name;

	private String assetCode;

	public Item(Long id, String name, String assetCode) {
		this.id = id;
		this.name = name;
		this.assetCode = assetCode;
	}

	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getAssetCode() {
		return assetCode;
	}

}
