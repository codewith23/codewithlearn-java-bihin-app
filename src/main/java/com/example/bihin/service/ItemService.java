package com.example.bihin.service;

import java.util.List;

import com.example.bihin.domain.Category;
import com.example.bihin.domain.Item;
import com.example.bihin.domain.ItemStatus;
import com.example.bihin.repository.CategoryRepository;
import com.example.bihin.repository.ItemRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// 備品に関する業務の入口。Controller は画面のことだけ、Repository は保存のことだけを知る
@Service
@Transactional
public class ItemService {

	private final ItemRepository repository;

	private final CategoryRepository categories;

	public ItemService(ItemRepository repository, CategoryRepository categories) {
		this.repository = repository;
		this.categories = categories;
	}

	// 状態が未指定なら名前だけ、指定があれば名前と状態の両方で絞る
	public Page<Item> search(String q, ItemStatus status, Pageable pageable) {
		if (status == null) {
			return repository.searchByName(q, pageable);
		}
		return repository.searchByNameAndStatus(q, status, pageable);
	}

	public Item get(Long id) {
		return repository.findByIdWithCategory(id).orElseThrow();
	}

	public List<Category> allCategories() {
		return categories.findAll();
	}

	// 登録・編集・削除は管理者だけ。URL の設定をすり抜けても、ここで止まる
	@PreAuthorize("hasRole('ADMIN')")
	public Item create(String name, String assetCode, Long categoryId, ItemStatus status, String note) {
		if (status == ItemStatus.ON_LOAN) {
			throw new InvalidStatusChangeException("「貸出中」にできるのは、詳細画面の「借りる」だけです");
		}
		Category category = categories.findById(categoryId).orElseThrow();
		Item item = new Item(name, assetCode, category);
		item.setStatus(status);
		item.setNote(note);
		return repository.save(item);
	}

	// 取り出した Entity を書き換えるだけで、トランザクションの終わりに UPDATE される
	@PreAuthorize("hasRole('ADMIN')")
	public Item update(Long id, String name, String assetCode, Long categoryId, ItemStatus status, String note) {
		Item item = get(id);
		checkStatusChange(item.getStatus(), status);
		item.setName(name);
		item.setAssetCode(assetCode);
		item.setCategory(categories.findById(categoryId).orElseThrow());
		item.setStatus(status);
		item.setNote(note);
		return item;
	}

	// 編集画面で変えてよい状態は「利用可能 → 廃棄」だけ。貸出中との行き来は「借りる」「返却する」が受け持つ
	private void checkStatusChange(ItemStatus current, ItemStatus next) {
		if (current == next) {
			return;
		}
		if (current == ItemStatus.ON_LOAN) {
			throw new InvalidStatusChangeException("貸出中の備品の状態は、編集では変えられません（返却すると利用可能に戻ります）");
		}
		if (current == ItemStatus.RETIRED) {
			throw new InvalidStatusChangeException("廃棄済みの備品は、ほかの状態に戻せません");
		}
		if (next == ItemStatus.ON_LOAN) {
			throw new InvalidStatusChangeException("「貸出中」にできるのは、詳細画面の「借りる」だけです");
		}
	}

	@PreAuthorize("hasRole('ADMIN')")
	public void delete(Long id) {
		repository.deleteById(id);
	}

}
