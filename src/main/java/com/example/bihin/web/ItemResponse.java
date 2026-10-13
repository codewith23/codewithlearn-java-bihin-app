package com.example.bihin.web;

import com.example.bihin.domain.Item;

// API で返す備品1件の形。Entity をそのまま返さず、外に見せる項目だけをここに並べる
public record ItemResponse(Long id, String name, String assetCode, String category, String status,
		String statusLabel) {

	public static ItemResponse from(Item item) {
		return new ItemResponse(item.getId(), item.getName(), item.getAssetCode(), item.getCategory().getName(),
				item.getStatus().name(), item.getStatus().label());
	}

}
