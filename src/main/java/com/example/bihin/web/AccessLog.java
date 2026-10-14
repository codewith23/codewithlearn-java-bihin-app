package com.example.bihin.web;

import com.example.bihin.service.AppUserService;

import jakarta.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

// 業務の出来事（貸出・返却）ではないが、後から調べる手がかりになる出来事をログに1行残す:
// 見つからない（404）・権限が無い（403）・ログインの失敗。
// 人を表すのは内部の番号（userId）だけ。利用者名・入力された値・URL の ? の後ろ（検索語など）は出さない
public final class AccessLog {

	private static final Logger log = LoggerFactory.getLogger(AccessLog.class);

	private static final int MAX_PATH_LENGTH = 120;

	private AccessLog() {
	}

	public static void notFound(HttpServletRequest request, AppUserService users) {
		log.info("見つかりません: status=404 method={} path={} userId={}", request.getMethod(), path(request),
				userId(users));
	}

	// reason: csrf＝CSRF 対策の印が無い・合わない／denied＝その操作の権限が無い
	public static void denied(HttpServletRequest request, AppUserService users, String reason) {
		log.warn("権限がありません: status=403 method={} path={} userId={} reason={}", request.getMethod(),
				path(request), userId(users), reason);
	}

	// だれとして入ろうとしたか（利用者名）は残さない。利用者名の欄にパスワードを打ってしまうこともあるため
	public static void loginFailed() {
		log.warn("ログインに失敗しました（利用者名とパスワードは記録しません）");
	}

	// ? の後ろは付けない。長すぎるパスは切る
	private static String path(HttpServletRequest request) {
		String path = request.getRequestURI();
		return path.length() <= MAX_PATH_LENGTH ? path : path.substring(0, MAX_PATH_LENGTH) + "...";
	}

	// ログイン中の利用者の内部の番号。ログインしていない・見つからないときは "-"
	private static String userId(AppUserService users) {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		if (authentication == null || authentication instanceof AnonymousAuthenticationToken) {
			return "-";
		}
		return users.findIdByUsername(authentication.getName()).map(String::valueOf).orElse("-");
	}

}
