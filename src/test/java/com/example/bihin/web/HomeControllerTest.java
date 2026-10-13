package com.example.bihin.web;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@WithMockUser(username = "sato")
class HomeControllerTest {

	@Autowired
	MockMvc mockMvc;

	@Test
	void トップページに備品アプリと表示される() throws Exception {
		mockMvc.perform(get("/"))
			.andExpect(status().isOk())
			.andExpect(content().string(org.hamcrest.Matchers.containsString("備品アプリ")));
	}

	@Test
	void 開発用のプロファイルではヘッダーに目印が出る() throws Exception {
		mockMvc.perform(get("/"))
			.andExpect(content().string(org.hamcrest.Matchers.containsString("開発用（データは再起動で消えます）")));
	}

}
