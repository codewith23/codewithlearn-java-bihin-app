package com.example.bihin;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

// 備品の置き場。この回はメモリ上の List（再起動すると消える）。DB は第8回
@Service
public class ItemStore {

	private final List<Item> items = new ArrayList<>();

	private long nextId = 1;

	public ItemStore() {
		add("プロジェクター", "PJ-001");
		add("デジタルカメラ", "CAM-001");
		add("電動ドライバー", "TOOL-001");
		add("三脚", "CAM-002");
	}

	public Item add(String name, String assetCode) {
		Item item = new Item(nextId++, name, assetCode);
		items.add(item);
		return item;
	}

	public List<Item> findByName(String q) {
		return items.stream()
			.filter(item -> item.getName().contains(q))
			.toList();
	}

	public Optional<Item> findById(Long id) {
		return items.stream()
			.filter(item -> item.getId().equals(id))
			.findFirst();
	}

}
