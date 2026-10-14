package com.example.bihin.web;

import java.io.IOException;

import jakarta.servlet.FilterChain;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

// /error は、エラーが起きたときにサーバーの中から呼ばれる画面。
// ブラウザのアドレス欄から直接開かれたときは、起きたエラーが無いので「エラー番号: 999」という意味の無い画面になっていた。
// 直接開かれたときは「そのページは無い」（404）として扱う
@Component
public class DirectErrorPathFilter extends OncePerRequestFilter {

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
			throws ServletException, IOException {
		// エラーのときの呼び出しには、状態コードが要求の属性として付いている。付いていなければ、外から直接開かれたもの
		boolean errorPath = request.getRequestURI().equals(request.getContextPath() + "/error");
		if (errorPath && request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE) == null) {
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
			return;
		}
		chain.doFilter(request, response);
	}

}
