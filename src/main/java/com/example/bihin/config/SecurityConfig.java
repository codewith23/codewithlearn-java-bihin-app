package com.example.bihin.config;

import com.example.bihin.service.AppUserService;
import com.example.bihin.web.AccessLog;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.access.AccessDeniedHandlerImpl;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.authentication.LoginUrlAuthenticationEntryPoint;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationFailureHandler;
import org.springframework.security.web.csrf.CsrfException;
import org.springframework.security.web.servlet.util.matcher.PathPatternRequestMatcher;

// ログインと権限の設定。「どの URL にログインが要るか」「どの URL が管理者だけか」を決める
// @EnableMethodSecurity: Service のメソッドに付けた @PreAuthorize を有効にする
@Configuration
@EnableMethodSecurity
public class SecurityConfig {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http, ObjectProvider<AppUserService> users)
			throws Exception {
		http
			// 上から順に当てはめ、最初に合ったものが使われる。狭い条件を先に書く
			.authorizeHttpRequests(auth -> auth
				// ログイン画面・CSS は誰でも見られる
				.requestMatchers("/login", "/css/**").permitAll()
				// Actuator: 生存確認（health）と info は誰でも。それ以外（metrics など）は管理者だけ
				.requestMatchers("/actuator/health", "/actuator/health/**", "/actuator/info").permitAll()
				.requestMatchers("/actuator/**").hasRole("ADMIN")
				// 利用者管理と、備品の登録・編集・削除は管理者だけ
				.requestMatchers("/admin/**").hasRole("ADMIN")
				.requestMatchers("/items/new", "/items/*/edit", "/items/*/delete").hasRole("ADMIN")
				.requestMatchers(HttpMethod.POST, "/items", "/items/*").hasRole("ADMIN")
				// それ以外はログインしていればよい
				.anyRequest().authenticated())
			// 自分で作ったログイン画面を使う。成功したらトップへ
			.formLogin(form -> form
				.loginPage("/login")
				.defaultSuccessUrl("/")
				.failureHandler(loginFailureHandler()))
			.logout(logout -> logout
				.logoutSuccessUrl("/login?logout"))
			// ログインしていないとき: API（/api/**）は 401 を返し、それ以外（画面）はログイン画面へ送る
			.exceptionHandling(ex -> ex
				.accessDeniedHandler(accessDeniedHandler(users))
				.defaultAuthenticationEntryPointFor(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED),
						PathPatternRequestMatcher.withDefaults().matcher("/api/**"))
				.defaultAuthenticationEntryPointFor(new LoginUrlAuthenticationEntryPoint("/login"),
						PathPatternRequestMatcher.withDefaults().matcher("/**")));
		return http.build();
	}

	// ログインに失敗したとき: ログに1行残してから、いつもどおりログイン画面（/login?error）へ戻す
	private AuthenticationFailureHandler loginFailureHandler() {
		AuthenticationFailureHandler usual = new SimpleUrlAuthenticationFailureHandler("/login?error");
		return (request, response, exception) -> {
			AccessLog.loginFailed();
			usual.onAuthenticationFailure(request, response, exception);
		};
	}

	// 権限が無いとき（CSRF 対策の印が無いときも含む）: ログに1行残してから、いつもどおり 403 を返す
	// ObjectProvider: 利用者を探す部品（AppUserService）を、設定を組み立てるときではなく、ログを書くときに受け取る
	private AccessDeniedHandler accessDeniedHandler(ObjectProvider<AppUserService> users) {
		AccessDeniedHandler usual = new AccessDeniedHandlerImpl();
		return (request, response, exception) -> {
			String reason = exception instanceof CsrfException ? "csrf" : "denied";
			AccessLog.denied(request, users.getObject(), reason);
			usual.handle(request, response, exception);
		};
	}

	// パスワードをハッシュにする道具。保存するときも、ログインで照合するときもこれを使う
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

}
