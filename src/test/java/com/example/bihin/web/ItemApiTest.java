package com.example.bihin.web;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class ItemApiTest {

	@Autowired
	MockMvc mockMvc;

	@Test
	@WithMockUser(username = "sato")
	void 備品の一覧がJSONで返る() throws Exception {
		mockMvc.perform(get("/api/items").param("q", "プロジェクター"))
			.andExpect(status().isOk())
			.andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
			.andExpect(jsonPath("$", hasSize(1)))
			.andExpect(jsonPath("$[0].name").value("プロジェクター"))
			.andExpect(jsonPath("$[0].assetCode").value("PJ-001"))
			.andExpect(jsonPath("$[0].category").value("映像機器"))
			.andExpect(jsonPath("$[0].status").value("AVAILABLE"))
			.andExpect(jsonPath("$[0].statusLabel").value("利用可能"));
	}

	@Test
	@WithMockUser(username = "sato")
	void 外に見せると決めた項目だけが入る() throws Exception {
		mockMvc.perform(get("/api/items"))
			.andExpect(status().isOk())
			.andExpect(content().string(not(containsString("version"))))
			.andExpect(content().string(not(containsString("note"))))
			.andExpect(content().string(not(containsString("createdAt"))));
	}

	@Test
	@WithMockUser(username = "sato")
	void 状態で絞り込める() throws Exception {
		mockMvc.perform(get("/api/items").param("status", "RETIRED").param("q", "プロジェクター"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$", hasSize(0)));
	}

	@Test
	void ログインしていないと401が返りログイン画面へは送られない() throws Exception {
		mockMvc.perform(get("/api/items"))
			.andExpect(status().isUnauthorized());
	}

}
