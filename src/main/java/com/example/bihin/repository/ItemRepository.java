package com.example.bihin.repository;

import java.util.List;
import java.util.Optional;

import com.example.bihin.domain.Item;

// 「備品をどこに置くか」の約束だけを決める。中身（メモリか DB か）は実装クラスが決める
public interface ItemRepository {

	List<Item> findByNameContaining(String q);

	Optional<Item> findById(Long id);

	Item save(Item item);

}
