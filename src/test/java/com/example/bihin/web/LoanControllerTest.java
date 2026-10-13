package com.example.bihin.web;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.flash;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.bihin.FixedClockConfig;
import com.example.bihin.domain.AppUser;
import com.example.bihin.domain.Category;
import com.example.bihin.domain.Item;
import com.example.bihin.domain.ItemStatus;
import com.example.bihin.domain.Loan;
import com.example.bihin.repository.AppUserRepository;
import com.example.bihin.repository.CategoryRepository;
import com.example.bihin.repository.ItemRepository;
import com.example.bihin.service.LoanService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

// 今日は 2026/10/07 に固定
@SpringBootTest
@AutoConfigureMockMvc
@Import(FixedClockConfig.class)
@WithMockUser(username = "tanaka")
@Transactional
class LoanControllerTest {

	@Autowired
	MockMvc mockMvc;

	@Autowired
	LoanService loanService;

	@Autowired
	ItemRepository items;

	@Autowired
	CategoryRepository categories;

	@Autowired
	AppUserRepository users;

	Item item;

	AppUser tanaka;

	@BeforeEach
	void setUp() {
		Category category = categories.findAll().get(0);
		item = items.save(new Item("モニター", "MON-001", category));
		tanaka = users.findAll().get(2);
	}

	@Test
	void 借りると詳細へ戻り貸出中になる() throws Exception {
		mockMvc.perform(post("/items/" + item.getId() + "/loans").with(csrf())
				.param("dueDate", "2026-10-20"))
			.andExpect(status().is3xxRedirection())
			.andExpect(redirectedUrl("/items/" + item.getId()))
			.andExpect(flash().attribute("message", "貸し出しました"));

		assertThat(item.getStatus()).isEqualTo(ItemStatus.ON_LOAN);
		assertThat(loanService.currentLoanOf(item.getId())).isPresent();
	}

	@Test
	void 貸出中の備品を借りようとするとエラーのフラッシュで詳細へ戻る() throws Exception {
		loanService.borrow(item.getId(), tanaka.getId(), null);

		mockMvc.perform(post("/items/" + item.getId() + "/loans").with(csrf()))
			.andExpect(status().is3xxRedirection())
			.andExpect(redirectedUrl("/items/" + item.getId()))
			.andExpect(flash().attribute("error", "この備品は貸出中のため借りられません"));
	}

	@Test
	void 返却すると詳細へ戻り利用可能になる() throws Exception {
		Loan loan = loanService.borrow(item.getId(), tanaka.getId(), null);

		mockMvc.perform(post("/loans/" + loan.getId() + "/return").with(csrf())
				.param("itemId", item.getId().toString()))
			.andExpect(status().is3xxRedirection())
			.andExpect(redirectedUrl("/items/" + item.getId()))
			.andExpect(flash().attribute("message", "返却しました"));

		assertThat(item.getStatus()).isEqualTo(ItemStatus.AVAILABLE);
	}

	@Test
	void 詳細画面に現在の貸出と履歴が出る() throws Exception {
		loanService.borrow(item.getId(), tanaka.getId(), null);

		mockMvc.perform(get("/items/" + item.getId()))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("田中")))
			.andExpect(content().string(containsString("返却する")))
			.andExpect(content().string(containsString("（貸出中）")));
	}

	@Test
	void 借りる人はフォームではなくログインした本人になる() throws Exception {
		AppUser sato = users.findAll().get(1);

		// userId を付けずに送っても 500 にならず、他人の id を付けて送っても無視される
		mockMvc.perform(post("/items/" + item.getId() + "/loans").with(csrf())
				.param("userId", sato.getId().toString()))
			.andExpect(status().is3xxRedirection())
			.andExpect(flash().attribute("message", "貸し出しました"));

		Loan loan = loanService.currentLoanOf(item.getId()).orElseThrow();
		assertThat(loan.getUser().getUsername()).isEqualTo("tanaka");
	}

	@Test
	void 返却期限に過去の日を送るとエラーのフラッシュで詳細へ戻り借りられない() throws Exception {
		mockMvc.perform(post("/items/" + item.getId() + "/loans").with(csrf())
				.param("dueDate", "2020-01-01"))
			.andExpect(status().is3xxRedirection())
			.andExpect(redirectedUrl("/items/" + item.getId()))
			.andExpect(flash().attribute("error", "返却期限は今日以降にしてください"));

		assertThat(item.getStatus()).isEqualTo(ItemStatus.AVAILABLE);
	}

}
