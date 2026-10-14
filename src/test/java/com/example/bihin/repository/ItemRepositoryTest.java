package com.example.bihin.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import com.example.bihin.domain.Item;
import com.example.bihin.domain.ItemStatus;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

// JPA まわりだけを起動する軽いテスト。H2 のメモリ DB を使い、各テスト後に巻き戻す
@DataJpaTest
class ItemRepositoryTest {

	@Autowired
	ItemRepository repository;

	@Test
	void 保存するとidが採番され取り出せる() {
		Item saved = repository.save(new Item("プロジェクター", "PJ-001"));

		assertThat(saved.getId()).isNotNull();
		assertThat(repository.findById(saved.getId())).isPresent();
	}

	@Test
	void 名前の一部で検索できる() {
		repository.save(new Item("デジタルカメラ", "CAM-001"));
		repository.save(new Item("三脚", "CAM-002"));

		List<Item> found = repository.findByNameContaining("カメラ");

		assertThat(found).hasSize(1);
		assertThat(found.get(0).getAssetCode()).isEqualTo("CAM-001");
	}

	@Test
	void 名前と状態の両方で絞れる() {
		Item retired = new Item("古いカメラ", "CAM-009");
		retired.setStatus(ItemStatus.RETIRED);
		repository.save(retired);
		repository.save(new Item("新しいカメラ", "CAM-010"));

		List<Item> found = repository.findByNameContainingAndStatus("カメラ", ItemStatus.RETIRED);

		assertThat(found).hasSize(1);
		assertThat(found.get(0).getName()).isEqualTo("古いカメラ");
	}

}
