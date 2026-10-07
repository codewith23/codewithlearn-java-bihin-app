package com.example.bihin.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;

import org.junit.jupiter.api.Test;

// Spring を起動しない、ただの単体テスト
class TodayServiceTest {

	Clock fixed = Clock.fixed(Instant.parse("2026-10-07T00:00:00Z"), ZoneId.of("Asia/Tokyo"));

	TodayService service = new TodayService(fixed);

	@Test
	void 今日の日付を返す() {
		assertThat(service.today()).isEqualTo(LocalDate.of(2026, 10, 7));
	}

	@Test
	void 日付はスラッシュ区切りで整形する() {
		assertThat(service.todayText()).isEqualTo("2026/10/07");
	}

}
