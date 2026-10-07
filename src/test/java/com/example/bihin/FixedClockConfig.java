package com.example.bihin;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;

// テストでは「今日」を 2026/10/07 に固定する（@Primary で ClockConfig の Bean より優先）
@TestConfiguration
public class FixedClockConfig {

	public static final Instant NOW = Instant.parse("2026-10-07T00:00:00Z");

	@Bean
	@Primary
	public Clock fixedClock() {
		return Clock.fixed(NOW, ZoneId.of("Asia/Tokyo"));
	}

}
