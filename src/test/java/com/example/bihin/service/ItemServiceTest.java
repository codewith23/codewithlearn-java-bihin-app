package com.example.bihin.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.NoSuchElementException;
import java.util.Optional;

import com.example.bihin.domain.Category;
import com.example.bihin.domain.Item;
import com.example.bihin.domain.ItemStatus;
import com.example.bihin.repository.CategoryRepository;
import com.example.bihin.repository.ItemRepository;
import com.example.bihin.repository.LoanRepository;
import com.example.bihin.repository.ReservationRepository;

import org.junit.jupiter.api.Test;

// Repository を Mockito で偽物にして、Service だけを試す
class ItemServiceTest {

	ItemRepository repository = mock(ItemRepository.class);

	CategoryRepository categories = mock(CategoryRepository.class);

	LoanRepository loans = mock(LoanRepository.class);

	ReservationRepository reservations = mock(ReservationRepository.class);

	ItemService service = new ItemService(repository, categories, loans, reservations);

	Category tool = new Category("工具");

	@Test
	void idで備品を取り出せる() {
		when(repository.findByIdWithCategory(1L)).thenReturn(Optional.of(new Item("プロジェクター", "PJ-001", tool)));

		Item item = service.get(1L);

		assertThat(item.getName()).isEqualTo("プロジェクター");
	}

	@Test
	void 無いidなら例外になる() {
		when(repository.findByIdWithCategory(99L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> service.get(99L)).isInstanceOf(NoSuchElementException.class);
	}

	@Test
	void 登録するとRepositoryに保存を頼む() {
		when(categories.findById(3L)).thenReturn(Optional.of(tool));
		when(repository.save(any())).thenReturn(new Item("ホワイトボード", "WB-001", tool));

		Item saved = service.create("ホワイトボード", "WB-001", 3L, ItemStatus.AVAILABLE, null);

		assertThat(saved.getName()).isEqualTo("ホワイトボード");
		verify(repository).save(any(Item.class));
	}

}
