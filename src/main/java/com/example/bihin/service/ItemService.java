package com.example.bihin.service;

import java.util.List;

import com.example.bihin.domain.Item;
import com.example.bihin.repository.ItemRepository;

import org.springframework.stereotype.Service;

// 備品に関する業務の入口。Controller は画面のことだけ、Repository は保存のことだけを知る
@Service
public class ItemService {

	private final ItemRepository repository;

	public ItemService(ItemRepository repository) {
		this.repository = repository;
	}

	public List<Item> search(String q) {
		return repository.findByNameContaining(q);
	}

	public Item get(Long id) {
		return repository.findById(id).orElseThrow();
	}

	public Item create(String name, String assetCode) {
		return repository.save(new Item(null, name, assetCode));
	}

}
