package com.example.bihin.repository;

import java.time.LocalDate;
import java.util.List;

import com.example.bihin.domain.Reservation;
import com.example.bihin.domain.ReservationStatus;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

	boolean existsByItemId(Long itemId);

	// 期間（from〜to）と重なる「予約中」の予約。重なりの条件は Reservation.overlaps と同じ
	@Query("""
			select r from Reservation r join fetch r.user
			where r.item.id = :itemId
			  and r.status = com.example.bihin.domain.ReservationStatus.ACTIVE
			  and r.startDate <= :to and r.endDate >= :from
			order by r.startDate
			""")
	List<Reservation> findActiveOverlapping(@Param("itemId") Long itemId, @Param("from") LocalDate from,
			@Param("to") LocalDate to);

	// 詳細画面の「予約状況」。予約した人の名前も出すので user を一緒に読む
	@EntityGraph(attributePaths = "user")
	List<Reservation> findByItemIdAndStatusOrderByStartDate(Long itemId, ReservationStatus status);

	// 「自分の履歴」。備品名を出すので item を一緒に読む
	@EntityGraph(attributePaths = "item")
	List<Reservation> findByUserIdOrderByStartDateDesc(Long userId);

}
