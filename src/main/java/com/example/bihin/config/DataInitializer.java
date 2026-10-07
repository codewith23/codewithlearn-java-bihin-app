package com.example.bihin.config;

import com.example.bihin.domain.Item;
import com.example.bihin.repository.ItemRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

// 起動時に固定の4件を入れる。すでにデータがあれば何もしない
@Component
public class DataInitializer implements CommandLineRunner {

	private final ItemRepository items;

	public DataInitializer(ItemRepository items) {
		this.items = items;
	}

	@Override
	public void run(String... args) {
		if (items.count() > 0) {
			return;
		}
		items.save(new Item("プロジェクター", "PJ-001"));
		items.save(new Item("デジタルカメラ", "CAM-001"));
		items.save(new Item("電動ドライバー", "TOOL-001"));
		items.save(new Item("三脚", "CAM-002"));
	}

}
