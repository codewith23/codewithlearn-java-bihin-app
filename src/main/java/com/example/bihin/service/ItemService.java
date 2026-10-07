package com.example.bihin.service;

import com.example.bihin.domain.Item;
import com.example.bihin.domain.ItemStatus;
import com.example.bihin.repository.ItemRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// 備品に関する業務の入口。Controller は画面のことだけ、Repository は保存のことだけを知る
@Service
@Transactional
public class ItemService {

	private final ItemRepository repository;

	public ItemService(ItemRepository repository) {
		this.repository = repository;
	}

	// 状態が未指定なら名前だけ、指定があれば名前と状態の両方で絞る
	public Page<Item> search(String q, ItemStatus status, Pageable pageable) {
		if (status == null) {
			return repository.findByNameContaining(q, pageable);
		}
		return repository.findByNameContainingAndStatus(q, status, pageable);
	}

	public Item get(Long id) {
		return repository.findById(id).orElseThrow();
	}

	public Item create(String name, String assetCode, ItemStatus status, String note) {
		Item item = new Item(name, assetCode);
		item.setStatus(status);
		item.setNote(note);
		return repository.save(item);
	}

	// 取り出した Entity を書き換えるだけで、トランザクションの終わりに UPDATE される
	public Item update(Long id, String name, String assetCode, ItemStatus status, String note) {
		Item item = get(id);
		item.setName(name);
		item.setAssetCode(assetCode);
		item.setStatus(status);
		item.setNote(note);
		return item;
	}

	public void delete(Long id) {
		repository.deleteById(id);
	}

}
