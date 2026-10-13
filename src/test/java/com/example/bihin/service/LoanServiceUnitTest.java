package com.example.bihin.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;

import com.example.bihin.domain.AppUser;
import com.example.bihin.domain.Category;
import com.example.bihin.domain.Item;
import com.example.bihin.domain.ItemStatus;
import com.example.bihin.domain.Loan;
import com.example.bihin.repository.AppUserRepository;
import com.example.bihin.repository.ItemRepository;
import com.example.bihin.repository.LoanRepository;
import com.example.bihin.repository.ReservationRepository;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

// Service の単体テスト。Spring も DB も起動しない。Repository は Mockito の偽物、時計は固定
// 「借りる」のルールだけを、いちばん速く確かめる
class LoanServiceUnitTest {

	LoanRepository loans = mock(LoanRepository.class);

	ItemRepository items = mock(ItemRepository.class);

	AppUserRepository users = mock(AppUserRepository.class);

	ReservationRepository reservations = mock(ReservationRepository.class);

	// 今日は 2026/10/07
	Clock clock = Clock.fixed(Instant.parse("2026-10-07T00:00:00Z"), ZoneId.of("Asia/Tokyo"));

	LoanService service = new LoanService(loans, items, users, reservations, clock);

	Item item = new Item("プロジェクター", "PJ-001", new Category("映像機器"));

	AppUser sato = new AppUser("sato", "佐藤", "USER");

	@Test
	void 借りると状態が貸出中になり今日から7日後が期限の貸出を保存する() {
		when(items.findById(1L)).thenReturn(Optional.of(item));
		when(users.findById(2L)).thenReturn(Optional.of(sato));
		when(reservations.findActiveOverlapping(any(), any(), any())).thenReturn(List.of());
		// save は「渡されたものをそのまま返す」ことにする（本物の Repository と同じ）
		when(loans.save(any())).thenAnswer(call -> call.getArgument(0));

		service.borrow(1L, 2L, null);

		assertThat(item.getStatus()).isEqualTo(ItemStatus.ON_LOAN);
		// 保存を頼まれた Loan の中身を取り出して確かめる
		ArgumentCaptor<Loan> saved = ArgumentCaptor.forClass(Loan.class);
		verify(loans).save(saved.capture());
		assertThat(saved.getValue().getLoanedAt()).isEqualTo(LocalDate.of(2026, 10, 7));
		assertThat(saved.getValue().getDueDate()).isEqualTo(LocalDate.of(2026, 10, 14));
	}

	@Test
	void 貸出中の備品は例外になり何も保存しない() {
		item.setStatus(ItemStatus.ON_LOAN);
		when(items.findById(1L)).thenReturn(Optional.of(item));

		assertThatThrownBy(() -> service.borrow(1L, 2L, null))
			.isInstanceOf(ItemNotAvailableException.class);

		verify(loans, never()).save(any());
	}

}
