package com.example.bihin.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.example.bihin.FixedClockConfig;
import com.example.bihin.domain.AppUser;
import com.example.bihin.domain.Category;
import com.example.bihin.domain.Item;
import com.example.bihin.domain.ItemStatus;
import com.example.bihin.domain.Loan;
import com.example.bihin.repository.AppUserRepository;
import com.example.bihin.repository.CategoryRepository;
import com.example.bihin.repository.ItemRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.context.annotation.Import;
import org.springframework.transaction.annotation.Transactional;

// 編集画面からの状態変更が、設計メモの状態遷移（利用可能 ⇄ 貸出中、利用可能 → 廃棄）を壊さないこと
@SpringBootTest
@WithMockUser(username = "admin", roles = "ADMIN")
@Import(FixedClockConfig.class)
@Transactional
class ItemStatusChangeTest {

	@Autowired
	ItemService itemService;

	@Autowired
	LoanService loanService;

	@Autowired
	ItemRepository items;

	@Autowired
	CategoryRepository categories;

	@Autowired
	AppUserRepository users;

	Category category;

	Item item;

	AppUser sato;

	@BeforeEach
	void setUp() {
		category = categories.save(new Category("テスト用"));
		item = items.save(new Item("テスト備品", "TEST-001", category));
		sato = users.findAll().get(1);
	}

	void edit(ItemStatus status) {
		itemService.update(item.getId(), item.getName(), item.getAssetCode(), category.getId(), status, null,
				currentVersion());
	}

	// 編集画面を開いたときに送られてくる版番号。貸出などの変更を DB に流してから読む
	Long currentVersion() {
		items.flush();
		return item.getVersion();
	}

	@Test
	void 利用可能な備品は編集で廃棄にできる() {
		edit(ItemStatus.RETIRED);

		assertThat(item.getStatus()).isEqualTo(ItemStatus.RETIRED);
	}

	@Test
	void 貸出中の備品は編集で利用可能に戻せない() {
		loanService.borrow(item.getId(), sato.getId(), null);

		assertThatThrownBy(() -> edit(ItemStatus.AVAILABLE))
			.isInstanceOf(InvalidStatusChangeException.class)
			.hasMessage("貸出中の備品の状態は、編集では変えられません（返却すると利用可能に戻ります）");
		assertThat(item.getStatus()).isEqualTo(ItemStatus.ON_LOAN);
	}

	@Test
	void 貸出中の備品は編集で廃棄にもできない() {
		loanService.borrow(item.getId(), sato.getId(), null);

		assertThatThrownBy(() -> edit(ItemStatus.RETIRED))
			.isInstanceOf(InvalidStatusChangeException.class);
	}

	@Test
	void 貸出中の備品でも名前や備考の編集はできる() {
		loanService.borrow(item.getId(), sato.getId(), null);

		itemService.update(item.getId(), "新しい名前", item.getAssetCode(), category.getId(), ItemStatus.ON_LOAN,
				"メモ", currentVersion());

		assertThat(item.getName()).isEqualTo("新しい名前");
		assertThat(item.getStatus()).isEqualTo(ItemStatus.ON_LOAN);
	}

	@Test
	void 編集や登録で貸出中にはできない() {
		assertThatThrownBy(() -> edit(ItemStatus.ON_LOAN))
			.isInstanceOf(InvalidStatusChangeException.class)
			.hasMessage("「貸出中」にできるのは、詳細画面の「借りる」だけです");
		assertThatThrownBy(
				() -> itemService.create("別の備品", "TEST-002", category.getId(), ItemStatus.ON_LOAN, null))
			.isInstanceOf(InvalidStatusChangeException.class);
	}

	@Test
	void 廃棄済みの備品はほかの状態に戻せない() {
		edit(ItemStatus.RETIRED);

		assertThatThrownBy(() -> edit(ItemStatus.AVAILABLE))
			.isInstanceOf(InvalidStatusChangeException.class)
			.hasMessage("廃棄済みの備品は、ほかの状態に戻せません");
	}

	@Test
	void 返却は廃棄済みの備品を利用可能に戻さない() {
		Loan loan = loanService.borrow(item.getId(), sato.getId(), null);
		// 画面からは起こせないが、DB に直接こうなっていた場合でも生き返らせない
		item.setStatus(ItemStatus.RETIRED);

		loanService.giveBack(loan.getId(), sato);

		assertThat(loan.isReturned()).isTrue();
		assertThat(item.getStatus()).isEqualTo(ItemStatus.RETIRED);
	}

}
