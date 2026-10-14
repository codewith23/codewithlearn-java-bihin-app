package com.example.bihin.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.bihin.FixedClockConfig;
import com.example.bihin.domain.AppUser;
import com.example.bihin.domain.Item;
import com.example.bihin.domain.Loan;
import com.example.bihin.repository.AppUserRepository;
import com.example.bihin.repository.CategoryRepository;
import com.example.bihin.repository.ItemRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.PageRequest;
import org.springframework.transaction.annotation.Transactional;

// 業務イベントがログに残ること、ログに個人の名前が出ないこと
@SpringBootTest
@Import(FixedClockConfig.class)
@Transactional
@ExtendWith(OutputCaptureExtension.class)
class BusinessLogTest {

	@Autowired
	LoanService loanService;

	@Autowired
	ItemService itemService;

	@Autowired
	ItemRepository items;

	@Autowired
	CategoryRepository categories;

	@Autowired
	AppUserRepository users;

	Item item;

	AppUser sato;

	@BeforeEach
	void setUp() {
		item = items.save(new Item("ログのテスト用", "LOG-001", categories.findAll().get(0)));
		sato = users.findByUsername("sato").orElseThrow();
	}

	@Test
	void 貸出と返却がログに残る(CapturedOutput output) {
		Loan loan = loanService.borrow(item.getId(), sato.getId(), null);
		loanService.giveBack(loan.getId(), sato);

		assertThat(output.getOut())
			.contains("貸出: loanId=" + loan.getId() + " itemId=" + item.getId() + " assetCode=LOG-001 userId="
					+ sato.getId() + " dueDate=2026-10-14")
			.contains("返却: loanId=" + loan.getId());
	}

	@Test
	void ログには利用者の名前も利用者名も出ない(CapturedOutput output) {
		Loan loan = loanService.borrow(item.getId(), sato.getId(), null);
		loanService.giveBack(loan.getId(), sato);

		assertThat(output.getOut()).doesNotContain("佐藤").doesNotContain("sato");
	}

	// 検索語は人が自由に打つ欄。入力をまるごとログに出さない
	@Test
	void 検索のログには検索語そのものを出さず長さだけを出す(CapturedOutput output) {
		itemService.search("山田さんのカメラ", null, PageRequest.of(0, 10));

		assertThat(output.getOut()).contains("検索: qLength=8 status=null page=0").doesNotContain("山田さんのカメラ");
	}

	@Test
	void 断った貸出は警告として残る(CapturedOutput output) {
		loanService.borrow(item.getId(), sato.getId(), null);

		try {
			loanService.borrow(item.getId(), sato.getId(), null);
		} catch (ItemNotAvailableException e) {
			// 期待どおり
		}

		assertThat(output.getOut()).contains("WARN").contains("貸出を断りました: itemId=" + item.getId());
	}

}
