package com.example.bihin.web;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import jakarta.servlet.RequestDispatcher;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

// エラーのときに、利用者向けの画面と文言が出ること
@SpringBootTest
@AutoConfigureMockMvc
@WithMockUser(username = "admin", roles = "ADMIN")
@Transactional
class ErrorPageTest {

	@Autowired
	MockMvc mockMvc;

	@Test
	void 無いidの備品は404の画面になる() throws Exception {
		mockMvc.perform(get("/items/999999"))
			.andExpect(status().isNotFound())
			.andExpect(content().string(containsString("ページが見つかりません")))
			.andExpect(content().string(not(containsString("NoSuchElementException"))));
	}

	// MockMvc は「エラー画面への転送」までは再現しないので、/error を状態コード付きで直接呼んで画面を確かめる
	// accept(TEXT_HTML): ブラウザと同じく「HTML がほしい」と伝える（付けないと JSON で返る）
	@Test
	void 権限が無いときの画面は403の文言になる() throws Exception {
		mockMvc.perform(get("/error").accept(MediaType.TEXT_HTML).requestAttr(RequestDispatcher.ERROR_STATUS_CODE, 403))
			.andExpect(status().isForbidden())
			.andExpect(content().string(containsString("この操作を行う権限がありません")));
	}

	@Test
	void 想定外のエラーの画面は例外の中身を見せない() throws Exception {
		mockMvc.perform(get("/error").accept(MediaType.TEXT_HTML).requestAttr(RequestDispatcher.ERROR_STATUS_CODE, 500)
				.requestAttr(RequestDispatcher.ERROR_EXCEPTION, new IllegalStateException("内部の事情")))
			.andExpect(status().isInternalServerError())
			.andExpect(content().string(containsString("エラーが発生しました")))
			.andExpect(content().string(not(containsString("内部の事情"))))
			.andExpect(content().string(not(containsString("IllegalStateException"))));
	}

}
