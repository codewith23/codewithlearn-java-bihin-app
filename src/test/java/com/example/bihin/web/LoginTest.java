package com.example.bihin.web;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.authenticated;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.unauthenticated;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.UUID;

import com.example.bihin.domain.AppUser;
import com.example.bihin.repository.AppUserRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;

// ログインまわり。ここだけは @WithMockUser を使わず、本物のログインを通す
@SpringBootTest
@AutoConfigureMockMvc
class LoginTest {

	// テスト用のパスワードもコードに書かない。実行のたびに作り、app.initial-password として渡す
	static final String PASSWORD = UUID.randomUUID().toString();

	@DynamicPropertySource
	static void initialPassword(DynamicPropertyRegistry registry) {
		registry.add("app.initial-password", () -> PASSWORD);
	}

	@Autowired
	MockMvc mockMvc;

	@Autowired
	AppUserRepository users;

	@Autowired
	PasswordEncoder passwordEncoder;

	@Test
	void ログインしていないと備品一覧はログイン画面へ送られる() throws Exception {
		mockMvc.perform(get("/items"))
			.andExpect(status().is3xxRedirection())
			.andExpect(redirectedUrl("/login"));
	}

	@Test
	void ログイン画面と生存確認はログインなしで見られる() throws Exception {
		mockMvc.perform(get("/login"))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("利用者名")))
			.andExpect(content().string(containsString("_csrf")));
		mockMvc.perform(get("/actuator/health"))
			.andExpect(status().isOk());
	}

	@Test
	void 正しいパスワードならログインできトップへ進む() throws Exception {
		mockMvc.perform(formLogin("/login").user("sato").password(PASSWORD))
			.andExpect(authenticated().withUsername("sato"))
			.andExpect(redirectedUrl("/"));
	}

	@Test
	void パスワードが違うとログインできない() throws Exception {
		mockMvc.perform(formLogin("/login").user("sato").password(PASSWORD + "x"))
			.andExpect(unauthenticated())
			.andExpect(redirectedUrl("/login?error"));
	}

	@Test
	void いない利用者でも同じ画面へ戻る() throws Exception {
		mockMvc.perform(formLogin("/login").user("nobody").password(PASSWORD))
			.andExpect(unauthenticated())
			.andExpect(redirectedUrl("/login?error"));
	}

	@Test
	void ログアウトするとログイン画面へ戻る() throws Exception {
		mockMvc.perform(post("/logout").with(user("sato")).with(csrf()))
			.andExpect(status().is3xxRedirection())
			.andExpect(redirectedUrl("/login?logout"));
	}

	@Test
	void CSRFのトークンが無いPOSTは403で止まる() throws Exception {
		mockMvc.perform(post("/items/1/loans").with(user("sato")))
			.andExpect(status().isForbidden());
	}

	@Test
	void パスワードはハッシュで保存され同じパスワードでもハッシュは違う() {
		AppUser sato = users.findByUsername("sato").orElseThrow();
		AppUser tanaka = users.findByUsername("tanaka").orElseThrow();

		assertThat(sato.getPasswordHash()).startsWith("$2").doesNotContain(PASSWORD);
		assertThat(passwordEncoder.matches(PASSWORD, sato.getPasswordHash())).isTrue();
		assertThat(sato.getPasswordHash()).isNotEqualTo(tanaka.getPasswordHash());
	}

}
