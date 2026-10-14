package com.example.bihin.repository;

import java.util.List;

import com.example.bihin.domain.Item;
import com.example.bihin.domain.ItemStatus;

import org.springframework.data.jpa.repository.JpaRepository;

// 実装クラスは書かない。Spring Data JPA がメソッド名から SQL を組み立てる
public interface ItemRepository extends JpaRepository<Item, Long> {

	List<Item> findByNameContaining(String q);

	List<Item> findByNameContainingAndStatus(String q, ItemStatus status);

}
