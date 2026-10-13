package com.example.bihin.config;

import java.time.Clock;
import java.time.ZoneId;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// 「今」を Bean にしておくと、テストで固定の日時に差し替えられる
@Configuration
public class ClockConfig {

	// 業務の「今日」を決める時刻帯。動かしている機械の時刻帯（Render は UTC）に任せず、ここで決める
	public static final ZoneId BUSINESS_ZONE = ZoneId.of("Asia/Tokyo");

	@Bean
	public Clock clock() {
		return Clock.system(BUSINESS_ZONE);
	}

}
