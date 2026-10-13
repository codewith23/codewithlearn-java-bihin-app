package com.example.bihin.web;

import com.example.bihin.service.ItemNotAvailableException;
import com.example.bihin.service.ItemReservedException;
import com.example.bihin.service.LoanAlreadyReturnedException;
import com.example.bihin.service.LoanService;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class LoanController {

	private final LoanService loanService;

	public LoanController(LoanService loanService) {
		this.loanService = loanService;
	}

	@PostMapping("/items/{id}/loans")
	public String borrow(@PathVariable Long id, LoanForm form,
			RedirectAttributes ra) {
		try {
			loanService.borrow(id, form.userId(), form.dueDate());
			ra.addFlashAttribute("message", "貸し出しました");
		} catch (ItemNotAvailableException | ItemReservedException e) {
			String msg = e.getMessage();
			ra.addFlashAttribute("error", msg);
		}
		return "redirect:/items/" + id;
	}

	@PostMapping("/loans/{id}/return")
	public String giveBack(@PathVariable Long id, @RequestParam Long itemId,
			RedirectAttributes ra) {
		try {
			loanService.giveBack(id);
			ra.addFlashAttribute("message", "返却しました");
		} catch (LoanAlreadyReturnedException e) {
			String msg = e.getMessage();
			ra.addFlashAttribute("error", msg);
		}
		return "redirect:/items/" + itemId;
	}

}
