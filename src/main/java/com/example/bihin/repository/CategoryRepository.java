package com.example.bihin.repository;

import java.util.Optional;

import com.example.bihin.domain.Category;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {

	// 初期データの投入で、同じ名前のカテゴリがすでにあるかを調べる
	Optional<Category> findByName(String name);

}
