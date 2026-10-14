package com.example.bihin.web;

import java.io.IOException;

import com.example.bihin.service.AppUserService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

// 応答が 404 になった要求を、ログに1行残す（無い番号の備品も、存在しない URL も、ここを通る）。
// 応答そのものは変えない。@Order(0): ログインの確認（Spring Security）より後ろ、DirectErrorPathFilter より前に置く
@Component
@Order(0)
public class NotFoundLogFilter extends OncePerRequestFilter {

	private final AppUserService userService;

	public NotFoundLogFilter(AppUserService userService) {
		this.userService = userService;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
			throws ServletException, IOException {
		chain.doFilter(request, response);
		// 先へ進めた結果を見る。画面を返す処理が終わった後なので、ここでは状態コードを読むだけ
		if (response.getStatus() == HttpServletResponse.SC_NOT_FOUND) {
			AccessLog.notFound(request, userService);
		}
	}

}
