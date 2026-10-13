package com.example.bihin.web;

import java.security.Principal;

import com.example.bihin.domain.AppUser;
import com.example.bihin.service.AppUserService;
import com.example.bihin.service.LoanService;
import com.example.bihin.service.ReservationService;
import com.example.bihin.service.TodayService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

// 「自分の履歴」。ログインした本人の予約と貸出を出す
@Controller
public class MyController {

	private final LoanService loanService;

	private final ReservationService reservationService;

	private final AppUserService userService;

	private final TodayService todayService;

	public MyController(LoanService loanService, ReservationService reservationService,
			AppUserService userService, TodayService todayService) {
		this.loanService = loanService;
		this.reservationService = reservationService;
		this.userService = userService;
		this.todayService = todayService;
	}

	// URL に利用者の id を入れない。だれの履歴かは、ログインの情報から決める
	@GetMapping("/my")
	public String my(Principal principal, Model model) {
		AppUser me = userService.getByUsername(principal.getName());
		model.addAttribute("me", me);
		model.addAttribute("loans", loanService.loansOf(me.getId()));
		model.addAttribute("reservations", reservationService.reservationsOf(me.getId()));
		model.addAttribute("today", todayService.today());
		return "my";
	}

}
