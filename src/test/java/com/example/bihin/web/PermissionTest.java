package com.example.bihin.web;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.bihin.domain.Item;
import com.example.bihin.repository.CategoryRepository;
import com.example.bihin.repository.ItemRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

// 権限（前編）。利用者（sato）と管理者（admin）で、開ける URL と、画面に出るリンクが違うのを確かめる
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class PermissionTest {

	@Autowired
	MockMvc mockMvc;

	@Autowired
	ItemRepository items;

	@Autowired
	CategoryRepository categories;

	Item item;

	@BeforeEach
	void setUp() {
		item = items.save(new Item("ホワイトボード", "WB-100", categories.findAll().get(0)));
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
			.andExpect(content().string(not(containsString("新しい備品を登録する"))));
		mockMvc.perform(get("/items/" + item.getId()))
			.andExpect(content().string(not(containsString("編集する"))))
			.andExpect(content().string(not(containsString("削除する"))));
	}

	@Test
	@WithMockUser(username = "admin", roles = "ADMIN")
	void 管理者の画面には管理者用のリンクが出る() throws Exception {
		mockMvc.perform(get("/items"))
			.andExpect(content().string(containsString("新しい備品を登録する")));
		mockMvc.perform(get("/items/" + item.getId()))
			.andExpect(content().string(containsString("編集する")));
	}

}
