package com.example.bihin.web;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;

// 「借りる」フォームの入力。dueDate は <input type="date"> の yyyy-MM-dd を受ける
// 借りる人はフォームから受け取らない（ログインした本人）
public record LoanForm(@DateTimeFormat(iso = ISO.DATE) LocalDate dueDate) {

}
