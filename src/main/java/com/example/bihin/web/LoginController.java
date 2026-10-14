package com.example.bihin.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

// ログイン画面を返すだけ。POST /login（照合）と POST /logout は Spring Security が処理する
@Controller
public class LoginController {

	@GetMapping("/login")
	public String login() {
		return "login";
	}

}
