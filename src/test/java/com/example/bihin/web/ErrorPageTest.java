package com.example.bihin.web;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.flash;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.bihin.domain.AppUser;
import com.example.bihin.domain.Item;
import com.example.bihin.repository.AppUserRepository;
import com.example.bihin.repository.CategoryRepository;
import com.example.bihin.repository.ItemRepository;
import com.example.bihin.service.LoanService;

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

	@Autowired
	ItemRepository items;

	@Autowired
	CategoryRepository categories;

	@Autowired
	AppUserRepository users;

	@Autowired
	LoanService loanService;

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

	@Test
	void 使われている管理番号で登録すると登録画面に理由が出る() throws Exception {
		mockMvc.perform(post("/items").with(csrf()).param("name", "二台目のプロジェクター").param("assetCode", "PJ-001")
				.param("categoryId", categories.findAll().get(0).getId().toString()))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("管理番号 PJ-001 はすでに使われています")));
	}

	@Test
	void 編集でほかの備品の管理番号に変えようとすると編集画面に理由が出る() throws Exception {
		Item item = items.save(new Item("延長コード", "EXT-900", categories.findAll().get(0)));

		mockMvc.perform(post("/items/" + item.getId()).with(csrf()).param("name", "延長コード")
				.param("assetCode", "PJ-001").param("categoryId", categories.findAll().get(0).getId().toString())
				.param("version", item.getVersion().toString()))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("管理番号 PJ-001 はすでに使われています")));
	}

	// 無い番号のカテゴリは、ページが無いのではなく入力の誤り。404 の画面ではなく、カテゴリの欄に理由を出す
	@Test
	void 無い番号のカテゴリで登録すると登録画面のカテゴリの欄に理由が出る() throws Exception {
		mockMvc.perform(post("/items").with(csrf()).param("name", "延長コード").param("assetCode", "EXT-902")
				.param("categoryId", "999999"))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("選んだカテゴリが見つかりません")))
			.andExpect(content().string(not(containsString("ページが見つかりません"))));
	}

	@Test
	void 無い番号のカテゴリに編集しようとすると編集画面のカテゴリの欄に理由が出る() throws Exception {
		Item item = items.save(new Item("延長コード", "EXT-903", categories.findAll().get(0)));

		mockMvc.perform(post("/items/" + item.getId()).with(csrf()).param("name", "延長コード")
				.param("assetCode", "EXT-903").param("categoryId", "999999")
				.param("version", item.getVersion().toString()))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("選んだカテゴリが見つかりません")))
			.andExpect(content().string(containsString("備品編集")));
	}

	// 直す前は、無い番号でも「削除しました」と出ていた
	@Test
	void 無い番号の備品を削除しようとすると404の画面になる() throws Exception {
		mockMvc.perform(post("/items/999999/delete").with(csrf()))
			.andExpect(status().isNotFound())
			.andExpect(content().string(containsString("ページが見つかりません")));
	}

	// 起きたエラーが無いのに /error を直接開いたとき（状態コードの属性が付いていない）。直す前は「エラー番号: 999」
	@Test
	void エラーの画面を直接開くと404になる() throws Exception {
		mockMvc.perform(get("/error").accept(MediaType.TEXT_HTML))
			.andExpect(status().isNotFound());
	}

	@Test
	void 貸出の記録がある備品は削除できず理由が出る() throws Exception {
		Item item = items.save(new Item("延長コード", "EXT-901", categories.findAll().get(0)));
		AppUser sato = users.findByUsername("sato").orElseThrow();
		loanService.giveBack(loanService.borrow(item.getId(), sato.getId(), null).getId(), sato);

		mockMvc.perform(post("/items/" + item.getId() + "/delete").with(csrf()))
			.andExpect(status().is3xxRedirection())
			.andExpect(redirectedUrl("/items/" + item.getId()))
			.andExpect(flash().attribute("error", containsString("貸出や予約の記録がある備品は削除できません")));

		assertThat(items.findById(item.getId())).isPresent();
	}

}
