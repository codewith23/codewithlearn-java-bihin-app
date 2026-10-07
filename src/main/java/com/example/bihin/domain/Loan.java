package com.example.bihin.domain;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

// 貸出の記録。returnedAt が null なら「貸出中」
@Entity
@Table(name = "loans")
public class Loan {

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
	private LocalDate loanedAt;

	@Column(nullable = false)
	private LocalDate dueDate;

	private LocalDate returnedAt;

	protected Loan() {
	}

	public Loan(Item item, AppUser user, LocalDate loanedAt, LocalDate dueDate) {
		this.item = item;
		this.user = user;
		this.loanedAt = loanedAt;
		this.dueDate = dueDate;
	}

	public boolean isReturned() {
		return returnedAt != null;
	}

	// 延滞は状態として持たず、「今日」との比較で求める
	public boolean isOverdue(LocalDate today) {
		return returnedAt == null
				&& dueDate.isBefore(today);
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

	public LocalDate getLoanedAt() {
		return loanedAt;
	}

	public LocalDate getDueDate() {
		return dueDate;
	}

	public LocalDate getReturnedAt() {
		return returnedAt;
	}

	public void setReturnedAt(LocalDate returnedAt) {
		this.returnedAt = returnedAt;
	}

}
