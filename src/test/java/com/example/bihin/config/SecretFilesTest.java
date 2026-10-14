package com.example.bihin.config;

import static org.assertj.core.api.Assertions.assertThat;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.junit.jupiter.api.Test;

// 秘密をリポジトリに入れないための決まりごとが、崩れていないこと
class SecretFilesTest {

	@Test
	void envの見本には名前だけがあり値が入っていない() throws Exception {
		List<String> lines = Files.readAllLines(Path.of(".env.example"));

		assertThat(lines)
			.filteredOn(line -> !line.isBlank() && !line.startsWith("#"))
			.isNotEmpty()
			.allMatch(line -> line.matches("[A-Z_]+="), "「名前=」だけの行（値なし）");
	}

	@Test
	void envファイルはGitにもDockerのイメージにも入らない() throws Exception {
		assertThat(Files.readAllLines(Path.of(".gitignore"))).contains(".env");
		assertThat(Files.readAllLines(Path.of(".dockerignore"))).contains(".env");
	}

	@Test
	void 設定ファイルにパスワードの値を直接書いていない() throws Exception {
		for (String name : List.of("application.properties", "application-dev.properties",
				"application-prod.properties")) {
			List<String> lines = Files.readAllLines(Path.of("src/main/resources", name));

			// password を含む設定は、値がすべて ${環境変数} の形であること
			assertThat(lines)
				.filteredOn(line -> !line.startsWith("#") && line.toLowerCase().contains("password"))
				.allMatch(line -> line.matches("[^=]+=\\$\\{[A-Z_]+(:)?\\}"), name + " の password の行");
		}
	}

	// テスト用の設定（src/test/resources/config）は、初期パスワードをテストの出力に出さないためのもの
	@Test
	void テスト用の設定のパスワードは実行のたびに作る値で直接は書いていない() throws Exception {
		List<String> lines = Files.readAllLines(Path.of("src/test/resources/config/application.properties"));

		assertThat(lines)
			.filteredOn(line -> !line.startsWith("#") && line.toLowerCase().contains("password"))
			.hasSize(2)
			.allMatch(line -> line.endsWith("=${random.uuid}"), "password の行は ${random.uuid}");
	}

}
