package com.example.bihin.service;

import java.time.Clock;
import java.time.LocalDate;
import java.util.List;

import com.example.bihin.domain.AppUser;
import com.example.bihin.domain.Item;
import com.example.bihin.domain.ItemStatus;
import com.example.bihin.domain.Reservation;
import com.example.bihin.domain.ReservationStatus;
import com.example.bihin.repository.AppUserRepository;
import com.example.bihin.repository.ItemRepository;
import com.example.bihin.repository.ReservationRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// 予約の登録と取消。「同じ備品の予約どうしは期間が重ならない」をここで守る
@Service
@Transactional
public class ReservationService {

	private static final Logger log = LoggerFactory.getLogger(ReservationService.class);

	private final ReservationRepository reservations;

	private final ItemRepository items;

	private final AppUserRepository users;

	private final Clock clock;

	public ReservationService(ReservationRepository reservations, ItemRepository items, AppUserRepository users,
			Clock clock) {
		this.reservations = reservations;
		this.items = items;
		this.users = users;
		this.clock = clock;
	}

	// 予約する: 日付を確かめる → 備品を確かめる → 重なりを確かめる → 記録を残す
	public Reservation reserve(Long itemId, Long userId,
			LocalDate start, LocalDate end) {
		checkPeriod(start, end);
		Item item = items.findByIdForReservation(itemId).orElseThrow();
		if (item.getStatus() == ItemStatus.RETIRED) {
			throw new InvalidReservationException("廃棄済みの備品は予約できません");
		}
		List<Reservation> overlapping =
				reservations.findActiveOverlapping(itemId, start, end);
		if (!overlapping.isEmpty()) {
			throw new ReservationOverlapException();
		}
		AppUser user = users.findById(userId).orElseThrow();
		Reservation reservation = reservations.save(new Reservation(item, user, start, end));
		log.info("予約: reservationId={} itemId={} userId={} period={}..{}",
				reservation.getId(), itemId, userId, start, end);
		return reservation;
	}

	private void checkPeriod(LocalDate start, LocalDate end) {
		if (start == null || end == null) {
			throw new InvalidReservationException("開始日と終了日を入力してください");
		}
		if (end.isBefore(start)) {
			throw new InvalidReservationException("終了日は開始日以降にしてください");
		}
		if (start.isBefore(LocalDate.now(clock))) {
			throw new InvalidReservationException("開始日は今日以降にしてください");
		}
	}

	// 取り消す: 本人か管理者だけ。「予約中」のものだけ取り消せる
	public Reservation cancel(Long reservationId, AppUser actor) {
		Reservation reservation = reservations.findById(reservationId).orElseThrow();
		boolean mine = reservation.getUser().getId().equals(actor.getId());
		if (!mine && !actor.isAdmin()) {
			throw new AccessDeniedException("自分の予約だけ取り消せます");
		}
		if (!reservation.isActive()) {
			throw new InvalidReservationException("この予約はすでに" + reservation.getStatus().label() + "になっています");
		}
		reservation.setStatus(ReservationStatus.CANCELLED);
		log.info("予約取消: reservationId={} itemId={} cancelledBy={}",
				reservationId, reservation.getItem().getId(), actor.getId());
		return reservation;
	}

	public List<Reservation> activeOf(Long itemId) {
		return reservations.findByItemIdAndStatusOrderByStartDate(itemId, ReservationStatus.ACTIVE);
	}

	public List<Reservation> reservationsOf(Long userId) {
		return reservations.findByUserIdOrderByStartDateDesc(userId);
	}

}
