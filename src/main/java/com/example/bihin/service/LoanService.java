package com.example.bihin.service;

import java.time.Clock;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.example.bihin.domain.AppUser;
import com.example.bihin.domain.Item;
import com.example.bihin.domain.ItemStatus;
import com.example.bihin.domain.Loan;
import com.example.bihin.domain.Reservation;
import com.example.bihin.domain.ReservationStatus;
import com.example.bihin.repository.AppUserRepository;
import com.example.bihin.repository.ItemRepository;
import com.example.bihin.repository.LoanRepository;
import com.example.bihin.repository.ReservationRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// 貸出と返却。備品の状態の変化（利用可能 ⇄ 貸出中）はここで守る
@Service
@Transactional
public class LoanService {

	public static final int DEFAULT_LOAN_DAYS = 7;

	// ログを書く道具。クラスごとに1つ用意する（どのクラスが出したログかが記録される）
	private static final Logger log = LoggerFactory.getLogger(LoanService.class);

	private final LoanRepository loans;

	private final ItemRepository items;

	private final AppUserRepository users;

	private final ReservationRepository reservations;

	private final Clock clock;

	public LoanService(LoanRepository loans, ItemRepository items, AppUserRepository users,
			ReservationRepository reservations, Clock clock) {
		this.loans = loans;
		this.items = items;
		this.users = users;
		this.reservations = reservations;
		this.clock = clock;
	}

	// 借りる: 状態を確かめてから変える。この順番を崩さない
	public Loan borrow(Long itemId, Long userId,
			LocalDate dueDate) {
		Item item = items.findById(itemId).orElseThrow();
		if (item.getStatus() != ItemStatus.AVAILABLE) {
			log.warn("貸出を断りました: itemId={} status={} userId={}", itemId, item.getStatus(), userId);
			throw new ItemNotAvailableException(item);
		}
		LocalDate today = LocalDate.now(clock);
		LocalDate due = dueOrDefault(dueDate);
		// 返却期限が今日より前だと、下の「今日〜返却期限」が期間として成り立たず、予約の確認をすり抜ける
		if (due.isBefore(today)) {
			throw new InvalidDueDateException();
		}
		// 借りる期間（今日〜返却期限）と重なる予約を確かめる
		List<Reservation> overlapping =
				reservations.findActiveOverlapping(itemId, today, due);
		for (Reservation r : overlapping) {
			if (!r.getUser().getId().equals(userId)) {
				throw new ItemReservedException(r);
			}
		}
		item.setStatus(ItemStatus.ON_LOAN);
		// ここまで来たら、重なっているのは自分の予約だけ。予約どおり借りたので「貸出済み」にする
		for (Reservation r : overlapping) {
			r.setStatus(ReservationStatus.FULFILLED);
		}
		AppUser user = users.findById(userId).orElseThrow();
		Loan loan = loans.save(new Loan(item, user, today, due));
		// 業務イベントを残す。{} に値が順に入る。人を表すのは id だけ（名前や利用者名は出さない）
		log.info("貸出: loanId={} itemId={} assetCode={} userId={} dueDate={}",
				loan.getId(), itemId, item.getAssetCode(), userId, due);
		return loan;
	}

	// 返却期限の指定が無ければ、今日から7日
	private LocalDate dueOrDefault(LocalDate dueDate) {
		return (dueDate != null) ? dueDate : defaultDueDate();
	}

	// 返す: 本人か管理者かを確かめ、二重返却を止めてから、利用可能に戻す
	public Loan giveBack(Long loanId, AppUser actor) {
		Loan loan = loans.findById(loanId).orElseThrow();
		boolean mine = loan.getUser().getId().equals(actor.getId());
		if (!mine && !actor.isAdmin()) {
			throw new AccessDeniedException("自分が借りた備品だけ返却できます");
		}
		if (loan.isReturned()) {
			throw new LoanAlreadyReturnedException(loan);
		}
		loan.setReturnedAt(LocalDate.now(clock));
		Item item = loan.getItem();
		// 利用可能に戻すのは「貸出中」のときだけ（廃棄済みを生き返らせない）
		if (item.getStatus() == ItemStatus.ON_LOAN) {
			item.setStatus(ItemStatus.AVAILABLE);
		}
		log.info("返却: loanId={} itemId={} userId={} returnedBy={} overdue={}",
				loanId, item.getId(), loan.getUser().getId(), actor.getId(),
				loan.getDueDate().isBefore(loan.getReturnedAt()));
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
		return loans.findFirstByItemIdAndReturnedAtIsNullOrderByIdDesc(itemId);
	}

	public List<Loan> loansOf(Long userId) {
		return loans.findByUserIdOrderByLoanedAtDesc(userId);
	}

}
