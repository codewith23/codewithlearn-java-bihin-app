package com.example.bihin.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.TimeZone;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Render の機械（UTC）で、登録日時・更新日時が9時間前に記録された不具合を再現したテスト。直したあとも残し、同じ不具合が戻ったら赤になるようにする
class TimestampZoneTest {

	static final ZoneId JAPAN = ZoneId.of("Asia/Tokyo");

	TimeZone original;

	// 動かす機械の時刻帯を、Render と同じ UTC にしておく
	@BeforeEach
	void useUtcLikeRender() {
		original = TimeZone.getDefault();
		TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
	}

	@AfterEach
	void restore() {
		TimeZone.setDefault(original);
	}

	@Test
	void 機械がUTCでも備品の登録日時と更新日時は日本時間で記録する() {
		Item item = new Item("プロジェクター", "PJ-001", null);
		item.onCreate();
		assertThat(Duration.between(item.getCreatedAt(), LocalDateTime.now(JAPAN)).abs()).isLessThan(Duration.ofMinutes(1));

		item.onUpdate();
		assertThat(Duration.between(item.getUpdatedAt(), LocalDateTime.now(JAPAN)).abs()).isLessThan(Duration.ofMinutes(1));
	}

	@Test
	void 機械がUTCでも利用者と予約の登録日時は日本時間で記録する() {
		AppUser user = new AppUser("sato", "佐藤", "USER");
		user.onCreate();
		assertThat(Duration.between(user.getCreatedAt(), LocalDateTime.now(JAPAN)).abs()).isLessThan(Duration.ofMinutes(1));

		Reservation reservation = new Reservation(null, null, null, null);
		reservation.onCreate();
		assertThat(Duration.between(reservation.getCreatedAt(), LocalDateTime.now(JAPAN)).abs()).isLessThan(Duration.ofMinutes(1));
	}

}
