package com.example.bihin.web;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.flash;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDate;

import com.example.bihin.FixedClockConfig;
import com.example.bihin.domain.AppUser;
import com.example.bihin.domain.Item;
import com.example.bihin.domain.ItemStatus;
import com.example.bihin.domain.Loan;
import com.example.bihin.domain.Reservation;
import com.example.bihin.domain.ReservationStatus;
import com.example.bihin.repository.AppUserRepository;
import com.example.bihin.repository.CategoryRepository;
import com.example.bihin.repository.ItemRepository;
import com.example.bihin.service.ItemService;
import com.example.bihin.service.LoanService;
import com.example.bihin.service.ReservationService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

// 権限。利用者（sato・tanaka）と管理者（admin）で、できることが違うのを確かめる
@SpringBootTest
@AutoConfigureMockMvc
@Import(FixedClockConfig.class)
@Transactional
class PermissionTest {

	static final LocalDate TODAY = LocalDate.of(2026, 10, 7);

	@Autowired
	MockMvc mockMvc;

	@Autowired
	ItemService itemService;

	@Autowired
	LoanService loanService;

	@Autowired
	ReservationService reservationService;

	@Autowired
	ItemRepository items;

	@Autowired
	CategoryRepository categories;

	@Autowired
	AppUserRepository users;

	Item item;

	AppUser admin;

	AppUser sato;

	AppUser tanaka;

	@BeforeEach
	void setUp() {
		item = items.save(new Item("ホワイトボード", "WB-100", categories.findAll().get(0)));
		admin = users.findByUsername("admin").orElseThrow();
		sato = users.findByUsername("sato").orElseThrow();
		tanaka = users.findByUsername("tanaka").orElseThrow();
	}

	@Test
	@WithMockUser(username = "sato")
	void 利用者は備品の登録画面も登録もできない() throws Exception {
		mockMvc.perform(get("/items/new"))
			.andExpect(status().isForbidden());
		mockMvc.perform(post("/items").with(csrf()).param("name", "勝手な備品").param("assetCode", "X-1")
				.param("categoryId", "1"))
			.andExpect(status().isForbidden());
	}

	@Test
	@WithMockUser(username = "sato")
	void 利用者は備品の編集も削除もできない() throws Exception {
		mockMvc.perform(get("/items/" + item.getId() + "/edit"))
			.andExpect(status().isForbidden());
		mockMvc.perform(post("/items/" + item.getId() + "/delete").with(csrf()))
			.andExpect(status().isForbidden());

		assertThat(items.findById(item.getId())).isPresent();
	}

	@Test
	@WithMockUser(username = "sato")
	void 利用者の画面には管理者用のリンクが出ない() throws Exception {
		mockMvc.perform(get("/items"))
			.andExpect(status().isOk())
			.andExpect(content().string(not(containsString("新しい備品を登録する"))))
			.andExpect(content().string(not(containsString("利用者管理"))));
		mockMvc.perform(get("/items/" + item.getId()))
			.andExpect(content().string(not(containsString("編集する"))))
			.andExpect(content().string(not(containsString("削除する"))));
	}

	@Test
	@WithMockUser(username = "admin", roles = "ADMIN")
	void 管理者の画面には管理者用のリンクが出る() throws Exception {
		mockMvc.perform(get("/items"))
			.andExpect(content().string(containsString("新しい備品を登録する")))
			.andExpect(content().string(containsString("利用者管理")));
		mockMvc.perform(get("/items/" + item.getId()))
			.andExpect(content().string(containsString("編集する")));
	}

	@Test
	@WithMockUser(username = "sato")
	void URLの保護をすり抜けてもServiceのメソッドで止まる() {
		assertThatThrownBy(() -> itemService.delete(item.getId()))
			.isInstanceOf(AccessDeniedException.class);
	}

	@Test
	@WithMockUser(username = "sato")
	void 他人が借りた備品は返却できずボタンも出ない() throws Exception {
		Loan loan = loanService.borrow(item.getId(), tanaka.getId(), null);

		mockMvc.perform(get("/items/" + item.getId()))
			.andExpect(content().string(not(containsString("返却する"))));
		mockMvc.perform(post("/loans/" + loan.getId() + "/return").with(csrf())
				.param("itemId", item.getId().toString()))
			.andExpect(status().isForbidden());

		assertThat(loan.isReturned()).isFalse();
		assertThat(item.getStatus()).isEqualTo(ItemStatus.ON_LOAN);
	}

	@Test
	@WithMockUser(username = "admin", roles = "ADMIN")
	void 管理者は他人が借りた備品を返却できる() throws Exception {
		Loan loan = loanService.borrow(item.getId(), tanaka.getId(), null);

		mockMvc.perform(post("/loans/" + loan.getId() + "/return").with(csrf())
				.param("itemId", item.getId().toString()))
			.andExpect(status().is3xxRedirection())
			.andExpect(flash().attribute("message", "返却しました"));

		assertThat(loan.isReturned()).isTrue();
	}

	@Test
	@WithMockUser(username = "sato")
	void 他人の予約は取り消せない() throws Exception {
		Reservation r = reservationService.reserve(item.getId(), tanaka.getId(), TODAY.plusDays(3),
				TODAY.plusDays(5));

		mockMvc.perform(post("/reservations/" + r.getId() + "/cancel").with(csrf())
				.param("itemId", item.getId().toString()))
			.andExpect(status().isForbidden());

		assertThat(r.getStatus()).isEqualTo(ReservationStatus.ACTIVE);
	}

	@Test
	@WithMockUser(username = "admin", roles = "ADMIN")
	void 管理者は他人の予約を取り消せる() throws Exception {
		Reservation r = reservationService.reserve(item.getId(), tanaka.getId(), TODAY.plusDays(3),
				TODAY.plusDays(5));

		mockMvc.perform(post("/reservations/" + r.getId() + "/cancel").with(csrf())
				.param("itemId", item.getId().toString()))
			.andExpect(status().is3xxRedirection());

		assertThat(r.getStatus()).isEqualTo(ReservationStatus.CANCELLED);
	}

	@Test
	@WithMockUser(username = "sato")
	void 利用者は利用者管理を開けない() throws Exception {
		mockMvc.perform(get("/admin/users"))
			.andExpect(status().isForbidden());
		mockMvc.perform(post("/admin/users/" + sato.getId() + "/role").with(csrf()).param("role", "ADMIN"))
			.andExpect(status().isForbidden());

		assertThat(sato.isAdmin()).isFalse();
	}

	@Test
	@WithMockUser(username = "admin", roles = "ADMIN")
	void 管理者は利用者の権限を変えられる() throws Exception {
		mockMvc.perform(get("/admin/users"))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("sato")))
			.andExpect(content().string(containsString("管理者にする")));

		mockMvc.perform(post("/admin/users/" + sato.getId() + "/role").with(csrf()).param("role", "ADMIN"))
			.andExpect(status().is3xxRedirection())
			.andExpect(flash().attribute("message", "佐藤 さんの権限を変更しました"));

		assertThat(sato.isAdmin()).isTrue();
	}

	@Test
	@WithMockUser(username = "admin", roles = "ADMIN")
	void 決めた値以外の権限を送ると理由を出して戻り権限は変わらない() throws Exception {
		mockMvc.perform(post("/admin/users/" + sato.getId() + "/role").with(csrf()).param("role", "X"))
			.andExpect(status().is3xxRedirection())
			.andExpect(redirectedUrl("/admin/users"))
			.andExpect(flash().attribute("error", "権限は USER か ADMIN のどちらかです"));

		assertThat(sato.getRole()).isEqualTo("USER");
	}

	@Test
	@WithMockUser(username = "admin", roles = "ADMIN")
	void 管理者でも自分自身の権限は変えられない() throws Exception {
		mockMvc.perform(post("/admin/users/" + admin.getId() + "/role").with(csrf()).param("role", "USER"))
			.andExpect(status().is3xxRedirection())
			.andExpect(flash().attribute("error", "自分自身の権限は変えられません"));

		assertThat(admin.isAdmin()).isTrue();
	}

}
