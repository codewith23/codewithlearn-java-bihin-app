package com.example.bihin.web;

import com.example.bihin.service.TodayService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

	private final TodayService todayService;

	// コンストラクタインジェクション。Spring が TodayService を用意して渡す
	public HomeController(TodayService todayService) {
		this.todayService = todayService;
	}

	@GetMapping("/")
	public String index(Model model) {
		model.addAttribute("today", todayService.todayText());
		return "index";
	}

}
