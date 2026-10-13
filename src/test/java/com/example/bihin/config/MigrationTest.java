package com.example.bihin.config;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.flywaydb.core.Flyway;
import org.flywaydb.core.api.MigrationInfo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

// マイグレーション（db/migration の SQL）が順に適用され、Entity と合っていること
// 合っていなければ ddl-auto=validate が起動を止めるので、このテストは起動の時点で失敗する
@SpringBootTest
class MigrationTest {

	@Autowired
	Flyway flyway;

	@Autowired
	JdbcTemplate jdbc;

	@Test
	void マイグレーションが番号の順にすべて適用されている() {
		MigrationInfo[] applied = flyway.info().applied();

		assertThat(applied).extracting(info -> info.getVersion().getVersion()).containsExactly("1", "2");
		assertThat(flyway.info().pending()).isEmpty();
	}

	@Test
	void V2で足した列に初期の利用者の登録日時が入っている() {
		List<String> empty = jdbc.queryForList("select username from users where created_at is null",
				String.class);

		assertThat(empty).isEmpty();
	}

}
