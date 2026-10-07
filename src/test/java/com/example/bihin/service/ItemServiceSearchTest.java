package com.example.bihin.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.bihin.domain.Item;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

// トランザクションの外（画面の描画と同じ状況）でカテゴリ名が読めることを確かめる
// join fetch を外すと LazyInitializationException になる
@SpringBootTest
class ItemServiceSearchTest {

	@Autowired
	ItemService service;

	@Test
	void 一覧はカテゴリも一緒に読んでいる() {
		Page<Item> page = service.search("", null, PageRequest.of(0, 10, Sort.by("id")));

		Item first = page.getContent().get(0);
		assertThat(first.getName()).isEqualTo("プロジェクター");
		assertThat(first.getCategory().getName()).isEqualTo("映像機器");
	}

	@Test
	void 詳細もカテゴリを一緒に読んでいる() {
		Item first = service.search("三脚", null, PageRequest.of(0, 1)).getContent().get(0);

		Item item = service.get(first.getId());

		assertThat(item.getCategory().getName()).isEqualTo("撮影機材");
	}

}
