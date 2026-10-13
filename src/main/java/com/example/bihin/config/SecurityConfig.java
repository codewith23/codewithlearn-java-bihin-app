package com.example.bihin.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.authentication.LoginUrlAuthenticationEntryPoint;
import org.springframework.security.web.servlet.util.matcher.PathPatternRequestMatcher;

// ログインと権限の設定。「どの URL にログインが要るか」「どの URL が管理者だけか」を決める
// @EnableMethodSecurity: Service のメソッドに付けた @PreAuthorize を有効にする
@Configuration
@EnableMethodSecurity
public class SecurityConfig {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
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
				.defaultSuccessUrl("/"))
			.logout(logout -> logout
				.logoutSuccessUrl("/login?logout"))
			// ログインしていないとき: API（/api/**）は 401 を返し、それ以外（画面）はログイン画面へ送る
			.exceptionHandling(ex -> ex
				.defaultAuthenticationEntryPointFor(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED),
						PathPatternRequestMatcher.withDefaults().matcher("/api/**"))
				.defaultAuthenticationEntryPointFor(new LoginUrlAuthenticationEntryPoint("/login"),
						PathPatternRequestMatcher.withDefaults().matcher("/**")));
		return http.build();
	}

	// パスワードをハッシュにする道具。保存するときも、ログインで照合するときもこれを使う
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

}
