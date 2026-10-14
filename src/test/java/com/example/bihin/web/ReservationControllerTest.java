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

import java.time.LocalDate;

import com.example.bihin.FixedClockConfig;
import com.example.bihin.domain.AppUser;
import com.example.bihin.domain.Category;
import com.example.bihin.domain.Item;
import com.example.bihin.domain.Reservation;
import com.example.bihin.domain.ReservationStatus;
import com.example.bihin.repository.AppUserRepository;
import com.example.bihin.repository.CategoryRepository;
import com.example.bihin.repository.ItemRepository;
import com.example.bihin.service.ReservationService;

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
@WithMockUser(username = "sato")
@Import(FixedClockConfig.class)
@Transactional
class ReservationControllerTest {

	static final LocalDate TODAY = LocalDate.of(2026, 10, 7);

	@Autowired
	MockMvc mockMvc;

	@Autowired
	ReservationService reservationService;

	@Autowired
	ItemRepository items;

	@Autowired
	CategoryRepository categories;

	@Autowired
	AppUserRepository users;

	Item item;

	AppUser sato;

	AppUser tanaka;

	@BeforeEach
	void setUp() {
		Category category = categories.findAll().get(0);
		item = items.save(new Item("スクリーン", "SCR-100", category));
		sato = users.findAll().get(1);
		tanaka = users.findAll().get(2);
	}

	@Test
	void 予約画面に備品名と予約状況が出る() throws Exception {
		reservationService.reserve(item.getId(), tanaka.getId(), TODAY.plusDays(3), TODAY.plusDays(5));

		mockMvc.perform(get("/items/" + item.getId() + "/reservations/new"))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("スクリーン")))
			.andExpect(content().string(containsString("2026/10/10")))
			.andExpect(content().string(containsString("田中")));
	}

	@Test
	void 予約すると詳細へ戻り予約状況に出る() throws Exception {
		mockMvc.perform(post("/items/" + item.getId() + "/reservations").with(csrf())
				.param("userId", sato.getId().toString())
				.param("startDate", "2026-10-20")
				.param("endDate", "2026-10-22"))
			.andExpect(status().is3xxRedirection())
			.andExpect(redirectedUrl("/items/" + item.getId()))
			.andExpect(flash().attribute("message", "予約しました"));

		mockMvc.perform(get("/items/" + item.getId()))
			.andExpect(content().string(containsString("2026/10/20")))
			.andExpect(content().string(containsString("取り消す")));
	}

	@Test
	void 重なる期間で予約しようとするとエラーのフラッシュで予約画面へ戻る() throws Exception {
		reservationService.reserve(item.getId(), tanaka.getId(), TODAY.plusDays(3), TODAY.plusDays(5));

		mockMvc.perform(post("/items/" + item.getId() + "/reservations").with(csrf())
				.param("userId", sato.getId().toString())
				.param("startDate", "2026-10-12")
				.param("endDate", "2026-10-13"))
			.andExpect(status().is3xxRedirection())
			.andExpect(redirectedUrl("/items/" + item.getId() + "/reservations/new"))
			.andExpect(flash().attribute("error", "この期間はすでに予約が入っています"));
	}

	@Test
	void 日付を入れずに送ると入力を促す() throws Exception {
		mockMvc.perform(post("/items/" + item.getId() + "/reservations").with(csrf())
				.param("userId", sato.getId().toString()))
			.andExpect(status().is3xxRedirection())
			.andExpect(flash().attribute("error", "開始日と終了日を入力してください"));
	}

	@Test
	void 取り消すと詳細へ戻り取消になる() throws Exception {
		Reservation r = reservationService.reserve(item.getId(), sato.getId(), TODAY.plusDays(3),
				TODAY.plusDays(5));

		mockMvc.perform(post("/reservations/" + r.getId() + "/cancel").with(csrf())
				.param("itemId", item.getId().toString()))
			.andExpect(status().is3xxRedirection())
			.andExpect(redirectedUrl("/items/" + item.getId()))
			.andExpect(flash().attribute("message", "予約を取り消しました"));

		assertThat(r.getStatus()).isEqualTo(ReservationStatus.CANCELLED);
	}

	@Test
	void 他人の予約と重なる期間で借りようとするとエラーのフラッシュで詳細へ戻る() throws Exception {
		reservationService.reserve(item.getId(), tanaka.getId(), TODAY.plusDays(3), TODAY.plusDays(5));

		mockMvc.perform(post("/items/" + item.getId() + "/loans").with(csrf())
				.param("userId", sato.getId().toString())
				.param("dueDate", "2026-10-14"))
			.andExpect(status().is3xxRedirection())
			.andExpect(redirectedUrl("/items/" + item.getId()))
			.andExpect(flash().attribute("error", "ほかの人の予約（2026/10/10〜2026/10/12）と重なるため借りられません"));
	}

	@Test
	void 自分の履歴に予約と貸出が出る() throws Exception {
		reservationService.reserve(item.getId(), sato.getId(), TODAY.plusDays(3), TODAY.plusDays(5));

		mockMvc.perform(get("/my").param("userId", sato.getId().toString()))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("スクリーン")))
			.andExpect(content().string(containsString("予約中")))
			.andExpect(content().string(containsString("貸出はありません")));
	}

}
