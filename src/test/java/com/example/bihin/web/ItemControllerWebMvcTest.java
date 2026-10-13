package com.example.bihin.web;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import com.example.bihin.config.SecurityConfig;
import com.example.bihin.domain.Category;
import com.example.bihin.domain.Item;
import com.example.bihin.domain.ItemStatus;
import com.example.bihin.service.AppUserService;
import com.example.bihin.service.DuplicateAssetCodeException;
import com.example.bihin.service.ItemService;
import com.example.bihin.service.LoanService;
import com.example.bihin.service.ReservationService;
import com.example.bihin.service.TodayService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.PageImpl;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

// @WebMvcTest: 画面の層（この Controller・テンプレート・Security の設定）だけを起動する。DB も Service も起動しない
// Service は @MockitoBean の偽物に差し替え、「Controller が Service をどう呼び、何を画面に出すか」だけを確かめる
@WebMvcTest(ItemController.class)
@Import(SecurityConfig.class)
class ItemControllerWebMvcTest {

	@Autowired
	MockMvc mockMvc;

	@MockitoBean
	ItemService itemService;

	@MockitoBean
	LoanService loanService;

	@MockitoBean
	ReservationService reservationService;

	@MockitoBean
	AppUserService userService;

	@MockitoBean
	TodayService todayService;

	@Test
	@WithMockUser(username = "sato")
	void 一覧はServiceが返した備品を表示する() throws Exception {
		Item item = new Item("プロジェクター", "PJ-001", new Category("映像機器"));
		when(itemService.search(eq(""), isNull(), any())).thenReturn(new PageImpl<>(List.of(item)));

		mockMvc.perform(get("/items"))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("プロジェクター")))
			.andExpect(content().string(containsString("映像機器")))
			.andExpect(content().string(containsString("利用可能")));
	}

	@Test
	@WithMockUser(username = "admin", roles = "ADMIN")
	void 入力に不備があればServiceを呼ばずに登録画面を返す() throws Exception {
		mockMvc.perform(post("/items").with(csrf()).param("name", "").param("assetCode", "X-1")
				.param("categoryId", "1"))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("名前を入力してください")));

		verify(itemService, never()).create(any(), any(), any(), any(), any());
	}

	@Test
	@WithMockUser(username = "admin", roles = "ADMIN")
	void 登録できたら一覧へリダイレクトする() throws Exception {
		mockMvc.perform(post("/items").with(csrf()).param("name", "ホワイトボード").param("assetCode", "WB-001")
				.param("categoryId", "1"))
			.andExpect(status().is3xxRedirection())
			.andExpect(redirectedUrl("/items"));

		verify(itemService).create("ホワイトボード", "WB-001", 1L, ItemStatus.AVAILABLE, null);
	}

	@Test
	@WithMockUser(username = "admin", roles = "ADMIN")
	void Serviceが重複の例外を投げたら管理番号の欄にエラーを出す() throws Exception {
		when(itemService.create(any(), any(), any(), any(), any()))
			.thenThrow(new DuplicateAssetCodeException("PJ-001"));

		mockMvc.perform(post("/items").with(csrf()).param("name", "二台目").param("assetCode", "PJ-001")
				.param("categoryId", "1"))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("管理番号 PJ-001 はすでに使われています")));
	}

	@Test
	@WithMockUser(username = "sato")
	void 利用者の登録は403になりServiceは呼ばれない() throws Exception {
		mockMvc.perform(post("/items").with(csrf()).param("name", "勝手な備品").param("assetCode", "X-1")
				.param("categoryId", "1"))
			.andExpect(status().isForbidden());

		verify(itemService, never()).create(any(), any(), any(), any(), any());
	}

}
