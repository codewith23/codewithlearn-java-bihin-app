package com.example.bihin.web;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

// Actuator の公開範囲。「だれに・どこまで見せるか」を確かめる
@SpringBootTest
@AutoConfigureMockMvc
class ActuatorTest {

	@Autowired
	MockMvc mockMvc;

	@Test
	void 生存確認はログインなしで見られるが内訳は出ない() throws Exception {
		mockMvc.perform(get("/actuator/health"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.status").value("UP"))
			.andExpect(content().string(not(containsString("components"))));
	}

	@Test
	@WithMockUser(username = "admin", roles = "ADMIN")
	void 管理者には生存確認の内訳としてDBの状態が出る() throws Exception {
		mockMvc.perform(get("/actuator/health"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.components.db.status").value("UP"));
	}

	@Test
	void infoはログインなしで見られる() throws Exception {
		mockMvc.perform(get("/actuator/info"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.app.name").value("bihin"));
	}

	@Test
	void metricsはログインしていないと見られない() throws Exception {
		mockMvc.perform(get("/actuator/metrics"))
			.andExpect(status().is3xxRedirection())
			.andExpect(redirectedUrl("/login"));
	}

	@Test
	@WithMockUser(username = "sato")
	void metricsは利用者には見せない() throws Exception {
		mockMvc.perform(get("/actuator/metrics"))
			.andExpect(status().isForbidden());
	}

	@Test
	@WithMockUser(username = "admin", roles = "ADMIN")
	void 管理者はmetricsを見られる() throws Exception {
		mockMvc.perform(get("/actuator/metrics"))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("jvm.memory.used")));
		mockMvc.perform(get("/actuator/metrics/jvm.memory.used"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.measurements[0].value").isNumber());
	}

	@Test
	@WithMockUser(username = "admin", roles = "ADMIN")
	void 公開していないenvは管理者でも見られない() throws Exception {
		mockMvc.perform(get("/actuator/env"))
			.andExpect(status().isNotFound());
	}

}
