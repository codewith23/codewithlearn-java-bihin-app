package com.example.bihin.web;

import java.security.Principal;
import java.time.LocalDate;
import java.util.List;

import com.example.bihin.domain.Loan;
import com.example.bihin.service.AppUserService;
import com.example.bihin.service.LoanService;
import com.example.bihin.service.TodayService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

	private final TodayService todayService;

	private final LoanService loanService;

	private final AppUserService userService;

	// コンストラクタインジェクション。Spring が各 Service を用意して渡す
	public HomeController(TodayService todayService, LoanService loanService, AppUserService userService) {
		this.todayService = todayService;
		this.loanService = loanService;
		this.userService = userService;
	}

	@GetMapping("/")
	public String index(Principal principal, Model model) {
		model.addAttribute("me", userService.getByUsername(principal.getName()));
		LocalDate today = todayService.today();
		List<Loan> loans = loanService.currentLoans();
		long overdue = loans.stream().filter(loan -> loan.isOverdue(today)).count();
		model.addAttribute("today", today);
		model.addAttribute("todayText", todayService.todayText());
		model.addAttribute("loans", loans);
		model.addAttribute("overdueCount", overdue);
		return "index";
	}

}
