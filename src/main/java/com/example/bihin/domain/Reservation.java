package com.example.bihin.domain;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.example.bihin.config.ClockConfig;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

// 予約の記録。「この備品を、この期間（開始日〜終了日）に使いたい」
@Entity
@Table(name = "reservations")
public class Reservation {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "item_id")
	private Item item;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "user_id")
	private AppUser user;

	@Column(nullable = false)
	private LocalDate startDate;

	@Column(nullable = false)
	private LocalDate endDate;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private ReservationStatus status = ReservationStatus.ACTIVE;

	@Column(nullable = false)
	private LocalDateTime createdAt;

	protected Reservation() {
	}

	public Reservation(Item item, AppUser user, LocalDate startDate, LocalDate endDate) {
		this.item = item;
		this.user = user;
		this.startDate = startDate;
		this.endDate = endDate;
	}

	@PrePersist
	void onCreate() {
		// 動かす機械の時刻帯（Render は UTC）に任せず、業務の時刻帯（日本時間）で記録する
		this.createdAt = LocalDateTime.now(ClockConfig.BUSINESS_ZONE);
	}

	// 期間の重なり判定。開始日も終了日も「その日を含む」
	// 重なる ⇔ 自分の開始が相手の終了以前 かつ 相手の開始が自分の終了以前
	public boolean overlaps(LocalDate from, LocalDate to) {
		return !startDate.isAfter(to)
				&& !from.isAfter(endDate);
	}

	public boolean isActive() {
		return status == ReservationStatus.ACTIVE;
	}

	// 期間が過ぎたかどうかは状態として持たず、「今日」との比較で求める（延滞と同じ考え方）
	public boolean isExpired(LocalDate today) {
		return isActive() && endDate.isBefore(today);
	}

	public Long getId() {
		return id;
	}

	public Item getItem() {
		return item;
	}

	public AppUser getUser() {
		return user;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public ReservationStatus getStatus() {
		return status;
	}

	public void setStatus(ReservationStatus status) {
		this.status = status;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

}
