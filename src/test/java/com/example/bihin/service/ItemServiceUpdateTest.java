package com.example.bihin.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDateTime;

import com.example.bihin.domain.Item;
import com.example.bihin.domain.ItemStatus;
import com.example.bihin.repository.CategoryRepository;
import com.example.bihin.repository.ItemRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;

// 本物の Service と H2 で、更新日時が自動で変わることを確かめる
@SpringBootTest
@WithMockUser(username = "admin", roles = "ADMIN")
class ItemServiceUpdateTest {

	@Autowired
	ItemService service;

	@Autowired
	ItemRepository repository;

	@Autowired
	CategoryRepository categories;

	@Test
	void 編集すると更新日時が変わる() throws Exception {
		Long categoryId = categories.findAll().get(0).getId();
		Long id = service.create("スピーカー", "SPK-001", categoryId, ItemStatus.AVAILABLE, null).getId();
		// DB に入った値で比べる（DB はマイクロ秒までしか持たないため）
		Item created = repository.findById(id).orElseThrow();
		LocalDateTime before = created.getUpdatedAt();
		Thread.sleep(10);

		service.update(id, "スピーカー", "SPK-001", categoryId, ItemStatus.RETIRED, "音が出ない");

		Item after = repository.findById(id).orElseThrow();
		assertThat(after.getUpdatedAt()).isAfter(before);
		assertThat(after.getCreatedAt()).isEqualTo(created.getCreatedAt());
		assertThat(after.getStatus()).isEqualTo(ItemStatus.RETIRED);
	}

}
