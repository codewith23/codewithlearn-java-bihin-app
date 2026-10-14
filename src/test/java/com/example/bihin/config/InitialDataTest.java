package com.example.bihin.config;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.bihin.repository.CategoryRepository;
import com.example.bihin.repository.ItemRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

// 初期データの投入を、同じ DB に対して何度動かしてもよいこと（データが残る DB で起動し直す場面）
// ほかのテストのデータと混ざらないよう、このクラスだけ別のメモリ内 DB を使う
@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:bihin-initial-data;DB_CLOSE_DELAY=-1")
class InitialDataTest {

	@Autowired
	DataInitializer initializer;

	@Autowired
	ItemRepository items;

	@Autowired
	CategoryRepository categories;

	@Test
	void 起動し直しても初期データは増えない() {
		// 起動のときに1回動いている。もう一度動かす＝同じ DB で起動し直す
		initializer.run();

		assertThat(categories.count()).isEqualTo(3);
		assertThat(items.count()).isEqualTo(4);
	}

	@Test
	void 備品を全部消してから起動し直しても止まらずカテゴリは増えない() {
		items.deleteAll();

		// 直す前は、残っているカテゴリと同じ名前を入れようとして、ここで一意制約の例外になった
		initializer.run();

		assertThat(categories.count()).isEqualTo(3);
		assertThat(items.count()).isEqualTo(4);
	}

}
