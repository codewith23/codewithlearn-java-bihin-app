package com.example.bihin.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

// ログインまわりの設定。「どの URL にログインが要るか」「ログイン画面はどこか」を決める
@Configuration
public class SecurityConfig {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
			// ログイン画面・CSS・生存確認は誰でも見られる。それ以外はログインが必要
			.authorizeHttpRequests(auth -> auth
				.requestMatchers("/login", "/css/**", "/actuator/health").permitAll()
				.anyRequest().authenticated())
			// 自分で作ったログイン画面を使う。成功したらトップへ
			.formLogin(form -> form
				.loginPage("/login")
				.defaultSuccessUrl("/"))
			.logout(logout -> logout
				.logoutSuccessUrl("/login?logout"));
		return http.build();
	}

	// パスワードをハッシュにする道具。保存するときも、ログインで照合するときもこれを使う
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

}
