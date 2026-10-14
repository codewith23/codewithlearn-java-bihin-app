package com.example.bihin.web;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.UUID;

import com.example.bihin.repository.AppUserRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

// 404・403・ログインの失敗がログに1行残ること。人を表すのは内部の番号だけで、利用者名や入力は出ないこと
@SpringBootTest
@AutoConfigureMockMvc
@ExtendWith(OutputCaptureExtension.class)
class AccessLogTest {

	@Autowired
	MockMvc mockMvc;

	@Autowired
	AppUserRepository users;

	Long idOf(String username) {
		return users.findByUsername(username).orElseThrow().getId();
	}

	@Test
	@WithMockUser(username = "admin", roles = "ADMIN")
	void 無い番号の備品を開くと404がログに残る(CapturedOutput output) throws Exception {
		mockMvc.perform(get("/items/999999")).andExpect(status().isNotFound());

		assertThat(output.getOut()).contains("INFO")
			.contains("見つかりません: status=404 method=GET path=/items/999999 userId=" + idOf("admin"));
	}

	@Test
	@WithMockUser(username = "sato")
	void 存在しないURLも404がログに残りURLのはてなの後ろは出ない(CapturedOutput output) throws Exception {
		mockMvc.perform(get("/nope").param("q", "naisho-no-kensakugo")).andExpect(status().isNotFound());

		assertThat(output.getOut()).contains("見つかりません: status=404 method=GET path=/nope userId=" + idOf("sato"))
			.doesNotContain("naisho-no-kensakugo");
	}

	@Test
	@WithMockUser(username = "sato")
	void 権限が無い操作は403が警告としてログに残り利用者名は出ない(CapturedOutput output) throws Exception {
		Long satoId = idOf("sato");

		mockMvc.perform(get("/admin/users")).andExpect(status().isForbidden());

		assertThat(output.getOut()).contains("WARN")
			.contains("権限がありません: status=403 method=GET path=/admin/users userId=" + satoId + " reason=denied")
			.doesNotContain("佐藤")
			.doesNotContain("sato");
	}

	@Test
	@WithMockUser(username = "admin", roles = "ADMIN")
	void 印の無いPOSTは理由がcsrfの403としてログに残る(CapturedOutput output) throws Exception {
		mockMvc.perform(post("/items/999999/delete")).andExpect(status().isForbidden());

		assertThat(output.getOut()).contains(
				"権限がありません: status=403 method=POST path=/items/999999/delete userId=" + idOf("admin") + " reason=csrf");
	}

	@Test
	void ログインの失敗は警告としてログに残り利用者名もパスワードも出ない(CapturedOutput output) throws Exception {
		String wrongPassword = "wrong-" + UUID.randomUUID();

		mockMvc.perform(formLogin().user("tanaka").password(wrongPassword))
			.andExpect(status().is3xxRedirection())
			.andExpect(redirectedUrl("/login?error"));

		assertThat(output.getOut()).contains("WARN")
			.contains("ログインに失敗しました")
			.doesNotContain("tanaka")
			.doesNotContain(wrongPassword);
	}

	@Test
	@WithMockUser(username = "sato")
	void 正常に開けたページは404や403のログを残さない(CapturedOutput output) throws Exception {
		mockMvc.perform(get("/items")).andExpect(status().isOk());

		assertThat(output.getOut()).doesNotContain("見つかりません: status=404").doesNotContain("権限がありません: status=403");
	}

}
