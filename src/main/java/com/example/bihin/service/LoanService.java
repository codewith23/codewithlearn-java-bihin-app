package com.example.bihin.service;

import java.time.Clock;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.example.bihin.domain.AppUser;
import com.example.bihin.domain.Item;
import com.example.bihin.domain.ItemStatus;
import com.example.bihin.domain.Loan;
import com.example.bihin.repository.AppUserRepository;
import com.example.bihin.repository.ItemRepository;
import com.example.bihin.repository.LoanRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// 貸出と返却。備品の状態の変化（利用可能 ⇄ 貸出中）はここで守る
@Service
@Transactional
public class LoanService {

	public static final int DEFAULT_LOAN_DAYS = 7;

	private final LoanRepository loans;

	private final ItemRepository items;

	private final AppUserRepository users;

	private final Clock clock;

	public LoanService(LoanRepository loans, ItemRepository items, AppUserRepository users, Clock clock) {
		this.loans = loans;
		this.items = items;
		this.users = users;
		this.clock = clock;
	}

	// 借りる: 状態を確かめてから変える。この順番を崩さない
	public Loan borrow(Long itemId, Long userId,
			LocalDate dueDate) {
		Item item = items.findById(itemId).orElseThrow();
		if (item.getStatus() != ItemStatus.AVAILABLE) {
			throw new ItemNotAvailableException(item);
		}
		item.setStatus(ItemStatus.ON_LOAN);
		AppUser user = users.findById(userId).orElseThrow();
		LocalDate today = LocalDate.now(clock);
		LocalDate due = dueOrDefault(dueDate);
		return loans.save(new Loan(item, user, today, due));
	}

	// 返却期限の指定が無ければ、今日から7日
	private LocalDate dueOrDefault(LocalDate dueDate) {
		return (dueDate != null) ? dueDate : defaultDueDate();
	}

	// 返す: 二重返却を止めてから、利用可能に戻す
	public Loan giveBack(Long loanId) {
		Loan loan = loans.findById(loanId).orElseThrow();
		if (loan.isReturned()) {
			throw new LoanAlreadyReturnedException(loan);
		}
		loan.setReturnedAt(LocalDate.now(clock));
		Item item = loan.getItem();
		// 利用可能に戻すのは「貸出中」のときだけ（廃棄済みを生き返らせない）
		if (item.getStatus() == ItemStatus.ON_LOAN) {
			item.setStatus(ItemStatus.AVAILABLE);
		}
		return loan;
	}

	public LocalDate defaultDueDate() {
		return LocalDate.now(clock).plusDays(DEFAULT_LOAN_DAYS);
	}

	public List<Loan> currentLoans() {
		return loans.findCurrentWithItemAndUser();
	}

	public List<Loan> historyOf(Long itemId) {
		return loans.findByItemIdOrderByLoanedAtDesc(itemId);
	}

	public Optional<Loan> currentLoanOf(Long itemId) {
		return loans.findByItemIdAndReturnedAtIsNull(itemId);
	}

	// 借りる人の選択肢。第17回でログインした本人に置き換える
	public List<AppUser> allUsers() {
		return users.findAll();
	}

}
