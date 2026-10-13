package com.example.bihin.repository;

import java.util.List;
import java.util.Optional;

import com.example.bihin.domain.Loan;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface LoanRepository extends JpaRepository<Loan, Long> {

	boolean existsByItemId(Long itemId);

	// 詳細画面の貸出履歴。利用者名も出すので @EntityGraph で user を一緒に読む（join fetch と同じ効果）
	@EntityGraph(attributePaths = "user")
	List<Loan> findByItemIdOrderByLoanedAtDesc(Long itemId);

	// 貸出中の記録は備品1つにつき最大1件のはず。万一2件以上あっても画面が落ちないよう、新しい1件だけを読む
	@EntityGraph(attributePaths = "user")
	Optional<Loan> findFirstByItemIdAndReturnedAtIsNullOrderByIdDesc(Long itemId);

	long countByItemIdAndReturnedAtIsNull(Long itemId);

	// 「自分の履歴」。備品名を出すので item を一緒に読む
	@EntityGraph(attributePaths = "item")
	List<Loan> findByUserIdOrderByLoanedAtDesc(Long userId);

	// トップ画面の「貸出中の備品」。備品と利用者を1回の SQL で読む
	@Query("select l from Loan l join fetch l.item join fetch l.user where l.returnedAt is null order by l.dueDate")
	List<Loan> findCurrentWithItemAndUser();

}
