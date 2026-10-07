package com.example.bihin.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.example.bihin.domain.Item;

import org.springframework.stereotype.Repository;

// メモリ上の List に置く実装。第8回で JPA（DB）の実装に置き換える
@Repository
public class InMemoryItemRepository implements ItemRepository {

	private final List<Item> items = new ArrayList<>();

	private long nextId = 1;

	public InMemoryItemRepository() {
		save(new Item(null, "プロジェクター", "PJ-001"));
		save(new Item(null, "デジタルカメラ", "CAM-001"));
		save(new Item(null, "電動ドライバー", "TOOL-001"));
		save(new Item(null, "三脚", "CAM-002"));
	}

	@Override
	public List<Item> findByNameContaining(String q) {
		return items.stream()
			.filter(item -> item.getName().contains(q))
			.toList();
	}

	@Override
	public Optional<Item> findById(Long id) {
		return items.stream()
			.filter(item -> item.getId().equals(id))
			.findFirst();
	}

	@Override
	public Item save(Item item) {
		Item saved = new Item(nextId++, item.getName(), item.getAssetCode());
		items.add(saved);
		return saved;
	}

}
