package com.example.bihin.repository;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.bihin.domain.Category;
import com.example.bihin.domain.Item;
import com.example.bihin.domain.ItemStatus;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

// JPA まわりだけを起動する軽いテスト。H2 のメモリ DB を使い、各テスト後に巻き戻す
@DataJpaTest
class ItemRepositoryTest {

	@Autowired
	ItemRepository repository;

	@Autowired
	CategoryRepository categories;

	Pageable firstPage = PageRequest.of(0, 10, Sort.by("id"));

	Category tool;

	@BeforeEach
	void setUp() {
		tool = categories.save(new Category("工具"));
	}

	@Test
	void 保存するとidが採番され取り出せる() {
		Item saved = repository.save(new Item("プロジェクター", "PJ-001", tool));

		assertThat(saved.getId()).isNotNull();
		assertThat(repository.findById(saved.getId())).isPresent();
	}

	@Test
	void 名前の一部で検索できる() {
		repository.save(new Item("デジタルカメラ", "CAM-001", tool));
		repository.save(new Item("三脚", "CAM-002", tool));

		Page<Item> found = repository.findByNameContaining("カメラ", firstPage);

		assertThat(found.getContent()).hasSize(1);
		assertThat(found.getContent().get(0).getAssetCode()).isEqualTo("CAM-001");
	}

	@Test
	void 名前と状態の両方で絞れる() {
		Item retired = new Item("古いカメラ", "CAM-009", tool);
		retired.setStatus(ItemStatus.RETIRED);
		repository.save(retired);
		repository.save(new Item("新しいカメラ", "CAM-010", tool));

		Page<Item> found = repository.findByNameContainingAndStatus("カメラ", ItemStatus.RETIRED, firstPage);

		assertThat(found.getTotalElements()).isEqualTo(1);
		assertThat(found.getContent().get(0).getName()).isEqualTo("古いカメラ");
	}

	@Test
	void 十一件あると二ページ目に一件残る() {
		for (int i = 1; i <= 11; i++) {
			repository.save(new Item("備品" + i, "X-" + i, tool));
		}

		Page<Item> first = repository.findByNameContaining("備品", firstPage);
		Page<Item> second = repository.findByNameContaining("備品", PageRequest.of(1, 10, Sort.by("id")));

		assertThat(first.getTotalElements()).isEqualTo(11);
		assertThat(first.getTotalPages()).isEqualTo(2);
		assertThat(first.getContent()).hasSize(10);
		assertThat(second.getContent()).hasSize(1);
		assertThat(second.getContent().get(0).getName()).isEqualTo("備品11");
	}

	@Test
	void 名前で並べ替えられる() {
		repository.save(new Item("三脚", "S-1", tool));
		repository.save(new Item("カメラ", "S-2", tool));

		Page<Item> byName = repository.findByNameContaining("", PageRequest.of(0, 10, Sort.by("name")));

		assertThat(byName.getContent().get(0).getName()).isEqualTo("カメラ");
	}

}
