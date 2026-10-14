package com.example.bihin.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.LocalDateTime;

import com.example.bihin.domain.Item;
import com.example.bihin.domain.ItemStatus;
import com.example.bihin.repository.CategoryRepository;
import com.example.bihin.repository.ItemRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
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

		service.update(id, "スピーカー", "SPK-001", categoryId, ItemStatus.RETIRED, "音が出ない", created.getVersion());

		Item after = repository.findById(id).orElseThrow();
		assertThat(after.getUpdatedAt()).isAfter(before);
		assertThat(after.getCreatedAt()).isEqualTo(created.getCreatedAt());
		assertThat(after.getStatus()).isEqualTo(ItemStatus.RETIRED);
	}

	// 編集画面を開いたときの版が古くなっていたら、上書きしない
	@Test
	void 古い版番号での編集は楽観ロックの失敗になり内容は変わらない() {
		Long categoryId = categories.findAll().get(0).getId();
		Long id = service.create("マイクスタンド", "MST-001", categoryId, ItemStatus.AVAILABLE, null).getId();
		Long opened = repository.findById(id).orElseThrow().getVersion();
		// 画面を開いている間に、ほかの人が先に更新した
		service.update(id, "マイクスタンド（大）", "MST-001", categoryId, ItemStatus.AVAILABLE, null, opened);

		assertThatThrownBy(() -> service.update(id, "マイクスタンド", "MST-001", categoryId, ItemStatus.AVAILABLE,
				"古い画面からの備考", opened))
			.isInstanceOf(ObjectOptimisticLockingFailureException.class);

		Item after = repository.findById(id).orElseThrow();
		assertThat(after.getName()).isEqualTo("マイクスタンド（大）");
		assertThat(after.getNote()).isNull();
	}

}
