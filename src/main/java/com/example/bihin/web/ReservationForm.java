package com.example.bihin.web;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;

// 「予約する」フォームの入力。日付は <input type="date"> の yyyy-MM-dd を受ける
// 予約する人はフォームから受け取らない（ログインした本人）
public record ReservationForm(@DateTimeFormat(iso = ISO.DATE) LocalDate startDate,
		@DateTimeFormat(iso = ISO.DATE) LocalDate endDate) {

}
