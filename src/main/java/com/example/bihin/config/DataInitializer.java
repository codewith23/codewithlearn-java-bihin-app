package com.example.bihin.config;

import com.example.bihin.domain.AppUser;
import com.example.bihin.domain.Category;
import com.example.bihin.domain.Item;
import com.example.bihin.repository.AppUserRepository;
import com.example.bihin.repository.CategoryRepository;
import com.example.bihin.repository.ItemRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

// 起動時に固定のデータを入れる。すでに備品があれば何もしない
@Component
public class DataInitializer implements CommandLineRunner {

	private final ItemRepository items;

	private final CategoryRepository categories;

	private final AppUserRepository users;

	public DataInitializer(ItemRepository items, CategoryRepository categories, AppUserRepository users) {
		this.items = items;
		this.categories = categories;
		this.users = users;
	}

	@Override
	public void run(String... args) {
		if (items.count() > 0) {
			return;
		}
		Category video = categories.save(new Category("映像機器"));
		Category camera = categories.save(new Category("撮影機材"));
		Category tool = categories.save(new Category("工具"));

		users.save(new AppUser("admin", "管理者", "ADMIN"));
		users.save(new AppUser("sato", "佐藤", "USER"));
		users.save(new AppUser("tanaka", "田中", "USER"));

		items.save(new Item("プロジェクター", "PJ-001", video));
		items.save(new Item("デジタルカメラ", "CAM-001", camera));
		items.save(new Item("電動ドライバー", "TOOL-001", tool));
		items.save(new Item("三脚", "CAM-002", camera));
	}

}
