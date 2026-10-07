package com.example.bihin.repository;

import com.example.bihin.domain.Item;
import com.example.bihin.domain.ItemStatus;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

// 実装クラスは書かない。Spring Data JPA がメソッド名から SQL を組み立てる
public interface ItemRepository extends JpaRepository<Item, Long> {

	// Pageable を受け取ると、LIMIT / OFFSET / ORDER BY も自動で付く
	Page<Item> findByNameContaining(String q, Pageable pageable);

	Page<Item> findByNameContainingAndStatus(String q, ItemStatus status, Pageable pageable);

}
