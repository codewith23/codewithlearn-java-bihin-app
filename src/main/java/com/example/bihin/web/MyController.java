package com.example.bihin.web;

import java.util.List;

import com.example.bihin.domain.AppUser;
import com.example.bihin.service.LoanService;
import com.example.bihin.service.ReservationService;
import com.example.bihin.service.TodayService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

// 「自分の履歴」。ログインがまだ無いので、だれの履歴かは select で選ぶ（第17回でログインした本人に置き換える）
@Controller
public class MyController {

	private final LoanService loanService;

	private final ReservationService reservationService;

	private final TodayService todayService;

	public MyController(LoanService loanService, ReservationService reservationService,
			TodayService todayService) {
		this.loanService = loanService;
		this.reservationService = reservationService;
		this.todayService = todayService;
	}

	// 例: /my?userId=2 。userId を省くと先頭の利用者
	@GetMapping("/my")
	public String my(@RequestParam(required = false) Long userId, Model model) {
		List<AppUser> users = loanService.allUsers();
		Long selected = (userId != null) ? userId : users.get(0).getId();
		model.addAttribute("users", users);
		model.addAttribute("userId", selected);
		model.addAttribute("loans", loanService.loansOf(selected));
		model.addAttribute("reservations", reservationService.reservationsOf(selected));
		model.addAttribute("today", todayService.today());
		return "my";
	}

}
