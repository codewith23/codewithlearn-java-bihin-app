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

import com.example.bihin.domain.Category;
import com.example.bihin.domain.Item;
import com.example.bihin.repository.CategoryRepository;
import com.example.bihin.repository.ItemRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@WithMockUser(username = "admin", roles = "ADMIN")
class ItemControllerTest {

	@Autowired
	MockMvc mockMvc;

	@Autowired
	ItemRepository repository;

	@Autowired
	CategoryRepository categories;

	Category anyCategory() {
		return categories.findAll().get(0);
	}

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

	// 「次へ」が並べ替えと件数を落とすと、1ページ10件・番号順の2ページ目に飛んでしまう
	@Test
	void 次へのリンクは並べ替えと一ページの件数を引き継ぐ() throws Exception {
		mockMvc.perform(get("/items").param("size", "2").param("sort", "assetCode,asc"))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("sort=assetCode,asc&amp;size=2&amp;page=1")));
	}

	@Test
	void 前へのリンクも並べ替えと一ページの件数を引き継ぐ() throws Exception {
		mockMvc.perform(get("/items").param("size", "2").param("sort", "assetCode,asc").param("page", "1"))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("sort=assetCode,asc&amp;size=2&amp;page=0")));
	}

	// 並べ替えや件数を付けずに開いた画面では、リンクの sort・size は空の値になる。空の値は「指定なし」と同じ扱い
	@Test
	void 並べ替えと件数が空のリンクは決めておいた並びと件数で開ける() throws Exception {
		mockMvc.perform(get("/items").param("q", "").param("status", "").param("sort", "").param("size", "")
				.param("page", "0"))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("1 / ")));
	}

	@Test
	void 登録すると一覧へ戻り件数が増える() throws Exception {
		mockMvc.perform(post("/items").with(csrf()).param("name", "ホワイトボード").param("assetCode", "WB-001")
				.param("categoryId", anyCategory().getId().toString()))
			.andExpect(status().is3xxRedirection())
			.andExpect(redirectedUrl("/items"))
			.andExpect(flash().attribute("message", "登録しました"));
		mockMvc.perform(get("/items"))
			.andExpect(content().string(containsString("ホワイトボード")));
	}

	@Test
	void カテゴリ付きで登録できる() throws Exception {
		Category tool = categories.findAll().stream()
			.filter(c -> c.getName().equals("工具"))
			.findFirst()
			.orElseThrow();

		mockMvc.perform(post("/items").with(csrf()).param("name", "ハンマー").param("assetCode", "TOOL-002")
				.param("categoryId", tool.getId().toString()))
			.andExpect(status().is3xxRedirection());

		Item saved = repository.searchByName("ハンマー", org.springframework.data.domain.Pageable.unpaged())
			.getContent().get(0);
		assertThat(saved.getCategory().getName()).isEqualTo("工具");
	}

	@Test
	void カテゴリ未選択なら登録画面に戻る() throws Exception {
		mockMvc.perform(post("/items").with(csrf()).param("name", "ペンチ").param("assetCode", "TOOL-003"))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("カテゴリを選んでください")));
	}

	@Test
	void 名前が空なら登録画面に戻りエラーが出る() throws Exception {
		mockMvc.perform(post("/items").with(csrf()).param("name", "").param("assetCode", "WB-002")
				.param("categoryId", anyCategory().getId().toString()))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("名前を入力してください")));
	}

	@Test
	void 詳細に管理番号が出る() throws Exception {
		Item item = repository.save(new Item("延長コード", "EXT-001", anyCategory()));

		mockMvc.perform(get("/items/" + item.getId()))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("EXT-001")));
	}

	@Test
	void 詳細に状態が日本語で出る() throws Exception {
		Item item = repository.save(new Item("照明", "LGT-001", anyCategory()));

		mockMvc.perform(get("/items/" + item.getId()))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("利用可能")))
			.andExpect(content().string(containsString("貸出履歴")));
	}

	@Test
	void 編集すると詳細へ戻り名前が変わる() throws Exception {
		Item item = repository.save(new Item("スクリーン", "SCR-001", anyCategory()));

		mockMvc.perform(post("/items/" + item.getId()).with(csrf()).param("name", "大型スクリーン").param("assetCode", "SCR-001")
				.param("categoryId", anyCategory().getId().toString()).param("version", item.getVersion().toString()))
			.andExpect(status().is3xxRedirection())
			.andExpect(redirectedUrl("/items/" + item.getId()))
			.andExpect(flash().attribute("message", "更新しました"));

		assertThat(repository.findById(item.getId()).orElseThrow().getName()).isEqualTo("大型スクリーン");
	}

	@Test
	void 備考を空で保存すると詳細の備考はなしと出る() throws Exception {
		Item item = repository.save(new Item("スピーカー", "SPK-900", anyCategory()));

		mockMvc.perform(post("/items/" + item.getId()).with(csrf()).param("name", "スピーカー").param("assetCode", "SPK-900")
				.param("categoryId", anyCategory().getId().toString()).param("note", "")
				.param("version", item.getVersion().toString()))
			.andExpect(status().is3xxRedirection());

		assertThat(repository.findById(item.getId()).orElseThrow().getNote()).isNull();
		mockMvc.perform(get("/items/" + item.getId()))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("<th>備考</th><td>（なし）</td>")));
	}

	// 直す前に保存された行には、空の文字の備考が残っていることがある
	@Test
	void 空の文字の備考が保存されている備品も詳細ではなしと出る() throws Exception {
		Item item = new Item("古いスピーカー", "SPK-901", anyCategory());
		item.setNote("");
		item = repository.save(item);

		mockMvc.perform(get("/items/" + item.getId()))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("<th>備考</th><td>（なし）</td>")));
	}

	@Test
	void 編集画面は開いたときの版番号を隠し項目で持つ() throws Exception {
		Item item = repository.save(new Item("延長ケーブル", "EXC-900", anyCategory()));

		mockMvc.perform(get("/items/" + item.getId() + "/edit"))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("name=\"version\" value=\"" + item.getVersion() + "\"")));
	}

	// 管理者2人が同じ備品の編集画面を開き、順に保存した場面。後から保存した側（古い画面）は上書きしない
	@Test
	void 古い編集画面からの更新は上書きせず理由を出して詳細へ戻す() throws Exception {
		Item item = repository.save(new Item("延長ケーブル", "EXC-901", anyCategory()));
		String opened = item.getVersion().toString();

		mockMvc.perform(post("/items/" + item.getId()).with(csrf()).param("name", "延長ケーブル（5m）").param("assetCode", "EXC-901")
				.param("categoryId", anyCategory().getId().toString()).param("version", opened))
			.andExpect(flash().attribute("message", "更新しました"));

		mockMvc.perform(post("/items/" + item.getId()).with(csrf()).param("name", "延長ケーブル").param("assetCode", "EXC-901")
				.param("categoryId", anyCategory().getId().toString()).param("note", "古い画面からの備考").param("version", opened))
			.andExpect(status().is3xxRedirection())
			.andExpect(redirectedUrl("/items/" + item.getId()))
			.andExpect(flash().attribute("error", containsString("ほかの人が先にこの備品を更新しました")));

		Item after = repository.findById(item.getId()).orElseThrow();
		assertThat(after.getName()).isEqualTo("延長ケーブル（5m）");
		assertThat(after.getNote()).isNull();
	}

	// 版番号を付けずに直接送られた更新も、上書きしない
	@Test
	void 版番号の無い更新は上書きしない() throws Exception {
		Item item = repository.save(new Item("延長ケーブル", "EXC-902", anyCategory()));

		mockMvc.perform(post("/items/" + item.getId()).with(csrf()).param("name", "書き換え").param("assetCode", "EXC-902")
				.param("categoryId", anyCategory().getId().toString()))
			.andExpect(status().is3xxRedirection())
			.andExpect(flash().attribute("error", containsString("ほかの人が先にこの備品を更新しました")));

		assertThat(repository.findById(item.getId()).orElseThrow().getName()).isEqualTo("延長ケーブル");
	}

	@Test
	void 削除すると一覧へ戻り消える() throws Exception {
		Item item = repository.save(new Item("マイク", "MIC-001", anyCategory()));

		mockMvc.perform(post("/items/" + item.getId() + "/delete").with(csrf()))
			.andExpect(status().is3xxRedirection())
			.andExpect(redirectedUrl("/items"))
			.andExpect(flash().attribute("message", "削除しました"));

		assertThat(repository.findById(item.getId())).isEmpty();
	}

	@Test
	void 貸出中の備品を編集で利用可能に変えようとすると編集画面に戻る() throws Exception {
		Item item = new Item("貸出中の備品", "LOAN-001", anyCategory());
		item.setStatus(com.example.bihin.domain.ItemStatus.ON_LOAN);
		repository.save(item);

		mockMvc.perform(post("/items/" + item.getId()).with(csrf()).param("name", "貸出中の備品").param("assetCode", "LOAN-001")
				.param("categoryId", anyCategory().getId().toString()).param("status", "AVAILABLE")
				.param("version", item.getVersion().toString()))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("貸出中の備品の状態は、編集では変えられません")));

		assertThat(repository.findById(item.getId()).orElseThrow().getStatus())
			.isEqualTo(com.example.bihin.domain.ItemStatus.ON_LOAN);
	}

}
