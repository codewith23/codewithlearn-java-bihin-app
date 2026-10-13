package com.example.bihin.config;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.ConfigDataApplicationContextInitializer;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;

// 設定ファイルの読まれ方だけを確かめる（アプリは起動しない。DB にもつながない）
class ProfileTest {

	// application.properties と application-<プロファイル>.properties を、起動時と同じ規則で読む
	ApplicationContextRunner runner = new ApplicationContextRunner()
		.withInitializer(new ConfigDataApplicationContextInitializer());

	@Test
	void プロファイルを指定しなければdevの設定が使われる() {
		runner.run(context -> {
			assertThat(context.getEnvironment().getProperty("app.dev-banner")).isEqualTo("true");
			assertThat(context.getEnvironment().getProperty("spring.datasource.url")).isNull();
		});
	}

	@Test
	void prodでは接続先を環境変数から組み立て目印は出さない() {
		runner.withPropertyValues("spring.profiles.active=prod", "DB_HOST=db.example.com", "DB_NAME=bihin",
				"DB_USER=app", "DB_PASSWORD=dummy", "DB_PARAMS=?sslmode=require")
			.run(context -> {
				assertThat(context.getEnvironment().getProperty("spring.datasource.url"))
					.isEqualTo("jdbc:postgresql://db.example.com:5432/bihin?sslmode=require");
				assertThat(context.getEnvironment().getProperty("app.dev-banner")).isEqualTo("false");
			});
	}

	@Test
	void 環境変数の形の名前で設定を上書きできる() {
		// 実際には OS の環境変数 SERVER_PORT=9090 や PORT=9090 で渡す。ここでは同じ優先順位の仕組みで渡している
		runner.withSystemProperties("PORT=9090")
			.run(context -> assertThat(context.getEnvironment().getProperty("server.port")).isEqualTo("9090"));
	}

	@Test
	void DB_PORTを省くと5432になりDB_PARAMSを省くとsslmodeが付かない() {
		runner.withPropertyValues("spring.profiles.active=prod", "DB_HOST=db.example.com", "DB_NAME=bihin",
				"DB_USER=app", "DB_PASSWORD=dummy")
			.run(context -> assertThat(context.getEnvironment().getProperty("spring.datasource.url"))
				.isEqualTo("jdbc:postgresql://db.example.com:5432/bihin"));
	}

	@Test
	void 本番のddl_autoはデータを消す設定になっていない() {
		runner.withPropertyValues("spring.profiles.active=prod")
			.run(context -> assertThat(context.getEnvironment().getProperty("spring.jpa.hibernate.ddl-auto"))
				.isNotIn("create", "create-drop"));
	}

}
