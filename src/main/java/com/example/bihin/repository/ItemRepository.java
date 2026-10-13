package com.example.bihin.repository;

import java.util.Optional;

import com.example.bihin.domain.Item;
import com.example.bihin.domain.ItemStatus;

import jakarta.persistence.LockModeType;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ItemRepository extends JpaRepository<Item, Long> {

	// 同じ管理番号がすでにあるか（登録用）／自分以外にあるか（編集用）
	boolean existsByAssetCode(String assetCode);

	boolean existsByAssetCodeAndIdNot(String assetCode, Long id);

	// 予約用。備品の行は書き換えないが、版番号だけ進める。同じ備品への予約や貸出が同時に来たら、片方が失敗する
	@Lock(LockModeType.OPTIMISTIC_FORCE_INCREMENT)
	@Query("select i from Item i where i.id = :id")
	Optional<Item> findByIdForReservation(@Param("id") Long id);

	// 詳細画面もカテゴリ名を出すので、1件取得でも一緒に読む
	@Query("select i from Item i join fetch i.category where i.id = :id")
	Optional<Item> findByIdWithCategory(@Param("id") Long id);

	// join fetch: 一覧の1回の SQL でカテゴリも一緒に読む（N+1 を避ける）
	// ページ送りと併用するときは、件数を数える countQuery を別に書く
	@Query(value = "select i from Item i join fetch i.category where i.name like %:q%",
			countQuery = "select count(i) from Item i where i.name like %:q%")
	Page<Item> searchByName(@Param("q") String q, Pageable pageable);

	@Query(value = "select i from Item i join fetch i.category where i.name like %:q% and i.status = :status",
			countQuery = "select count(i) from Item i where i.name like %:q% and i.status = :status")
	Page<Item> searchByNameAndStatus(@Param("q") String q, @Param("status") ItemStatus status, Pageable pageable);

}
