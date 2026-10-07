package com.example.bihin.web;

import java.time.LocalDate;
import java.util.List;

import com.example.bihin.domain.Loan;
import com.example.bihin.service.LoanService;
import com.example.bihin.service.TodayService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

	private final TodayService todayService;

	private final LoanService loanService;

	// コンストラクタインジェクション。Spring が各 Service を用意して渡す
	public HomeController(TodayService todayService, LoanService loanService) {
		this.todayService = todayService;
		this.loanService = loanService;
	}

	@GetMapping("/")
	public String index(Model model) {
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
