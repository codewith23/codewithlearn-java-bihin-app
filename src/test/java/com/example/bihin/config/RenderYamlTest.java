package com.example.bihin.config;

import static org.assertj.core.api.Assertions.assertThat;

import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;

// render.yaml にパスワードを書いていないこと（接続先を自分の値に書き換えたあとも通る）
class RenderYamlTest {

	@Test
	void パスワードは値を書かず画面入力になっている() throws Exception {
		String yaml = Files.readString(Path.of("render.yaml"));

		// DB_PASSWORD の次の行は sync: false（値を書かない）
		assertThat(yaml).containsPattern("key: DB_PASSWORD\\s+sync: false");
		// 接続文字列（パスワード入り）を丸ごと貼っていない
		assertThat(yaml).doesNotContain("postgresql://");
	}

}
