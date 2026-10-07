package com.example.bihin.web;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.flash;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.bihin.domain.Item;
import com.example.bihin.repository.ItemRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class ItemControllerTest {

	@Autowired
	MockMvc mockMvc;

	@Autowired
	ItemRepository repository;

	@Test
	void 一覧に備品の名前が出る() throws Exception {
		mockMvc.perform(get("/items"))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("プロジェクター")))
			.andExpect(content().string(containsString("デジタルカメラ")))
			.andExpect(content().string(containsString("電動ドライバー")))
			.andExpect(content().string(containsString("三脚")));
	}

	@Test
	void 該当なしのときは案内文が出る() throws Exception {
		mockMvc.perform(get("/items").param("q", "存在しない"))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("該当する備品はありません")));
	}

	@Test
	void 検索語で絞り込める() throws Exception {
		mockMvc.perform(get("/items").param("q", "カメラ"))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("デジタルカメラ")))
			.andExpect(content().string(not(containsString("三脚"))));
	}

	@Test
	void 状態で絞り込める() throws Exception {
		mockMvc.perform(get("/items").param("status", "RETIRED"))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("該当する備品はありません")));
	}

	@Test
	void ページ送りの表示が出る() throws Exception {
		mockMvc.perform(get("/items").param("page", "0").param("size", "2"))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("1 / ")))
			.andExpect(content().string(containsString("次へ")));
	}

	@Test
	void 登録すると一覧へ戻り件数が増える() throws Exception {
		mockMvc.perform(post("/items").param("name", "ホワイトボード").param("assetCode", "WB-001"))
			.andExpect(status().is3xxRedirection())
			.andExpect(redirectedUrl("/items"))
			.andExpect(flash().attribute("message", "登録しました"));
		mockMvc.perform(get("/items"))
			.andExpect(content().string(containsString("ホワイトボード")));
	}

	@Test
	void 名前が空なら登録画面に戻りエラーが出る() throws Exception {
		mockMvc.perform(post("/items").param("name", "").param("assetCode", "WB-002"))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("名前を入力してください")));
	}

	@Test
	void 詳細に管理番号が出る() throws Exception {
		Item item = repository.save(new Item("延長コード", "EXT-001"));

		mockMvc.perform(get("/items/" + item.getId()))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("EXT-001")));
	}

	@Test
	void 詳細に状態が日本語で出る() throws Exception {
		Item item = repository.save(new Item("照明", "LGT-001"));

		mockMvc.perform(get("/items/" + item.getId()))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("利用可能")))
			.andExpect(content().string(containsString("貸出履歴")));
	}

	@Test
	void 編集すると詳細へ戻り名前が変わる() throws Exception {
		Item item = repository.save(new Item("スクリーン", "SCR-001"));

		mockMvc.perform(post("/items/" + item.getId()).param("name", "大型スクリーン").param("assetCode", "SCR-001"))
			.andExpect(status().is3xxRedirection())
			.andExpect(redirectedUrl("/items/" + item.getId()))
			.andExpect(flash().attribute("message", "更新しました"));

		assertThat(repository.findById(item.getId()).orElseThrow().getName()).isEqualTo("大型スクリーン");
	}

	@Test
	void 削除すると一覧へ戻り消える() throws Exception {
		Item item = repository.save(new Item("マイク", "MIC-001"));

		mockMvc.perform(post("/items/" + item.getId() + "/delete"))
			.andExpect(status().is3xxRedirection())
			.andExpect(redirectedUrl("/items"))
			.andExpect(flash().attribute("message", "削除しました"));

		assertThat(repository.findById(item.getId())).isEmpty();
	}

}
