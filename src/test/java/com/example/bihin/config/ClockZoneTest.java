package com.example.bihin.config;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.util.TimeZone;

import com.example.bihin.domain.Loan;

import org.junit.jupiter.api.Test;

// 第11回の不具合（朝9時まで「今日」が昨日になる）を再現したテスト。直したあとも残し、同じ不具合が戻ったら赤になるようにする
class ClockZoneTest {

	// 日本時間 2026/10/08 00:30（＝ UTC では 2026/10/07 15:30）
	static final Instant JUST_AFTER_MIDNIGHT_IN_JAPAN = Instant.parse("2026-10-07T15:30:00Z");

	Clock appClock = new ClockConfig().clock();

	@Test
	void 日本時間の深夜0時半は日本の日付で今日を決める() {
		LocalDate today = LocalDate.now(Clock.fixed(JUST_AFTER_MIDNIGHT_IN_JAPAN, appClock.getZone()));

		assertThat(today).isEqualTo(LocalDate.of(2026, 10, 8));
	}

	@Test
	void 返却期限が昨日の貸出は日付が変わった直後から延滞になる() {
		LocalDate today = LocalDate.now(Clock.fixed(JUST_AFTER_MIDNIGHT_IN_JAPAN, appClock.getZone()));
		// 10/01 に借りて、返却期限は 10/07
		Loan loan = new Loan(null, null, LocalDate.of(2026, 10, 1), LocalDate.of(2026, 10, 7));

		assertThat(loan.isOverdue(today)).isTrue();
	}

	@Test
	void 動かす機械の時刻帯が変わってもアプリの時刻帯は変わらない() {
		TimeZone original = TimeZone.getDefault();
		try {
			// 動かす機械の時刻帯を日本以外に変えてから、アプリの時計を作る
			TimeZone.setDefault(TimeZone.getTimeZone("America/New_York"));

			assertThat(new ClockConfig().clock().getZone().getId()).isEqualTo("Asia/Tokyo");
		} finally {
			// ほかのテストに影響しないように、元の時刻帯に戻す
			TimeZone.setDefault(original);
		}
	}

}
