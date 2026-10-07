package com.example.bihin.web;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;

// 「借りる」フォームの入力。dueDate は <input type="date"> の yyyy-MM-dd を受ける
public record LoanForm(Long userId, @DateTimeFormat(iso = ISO.DATE) LocalDate dueDate) {

}
