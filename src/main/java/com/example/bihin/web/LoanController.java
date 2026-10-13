package com.example.bihin.web;

import java.security.Principal;

import com.example.bihin.domain.AppUser;
import com.example.bihin.service.AppUserService;
import com.example.bihin.service.InvalidDueDateException;
import com.example.bihin.service.ItemNotAvailableException;
import com.example.bihin.service.ItemReservedException;
import com.example.bihin.service.LoanAlreadyReturnedException;
import com.example.bihin.service.LoanService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class LoanController {

	static final String CONFLICT_MESSAGE = "ほかの人が先にこの備品を更新しました。いまの状態を確かめてから、もう一度お試しください";

	private static final Logger log = LoggerFactory.getLogger(LoanController.class);

	private final LoanService loanService;

	private final AppUserService userService;

	public LoanController(LoanService loanService, AppUserService userService) {
		this.loanService = loanService;
		this.userService = userService;
	}

	// Principal: ログイン中の利用者。Spring Security が用意して渡してくれる
	@PostMapping("/items/{id}/loans")
	public String borrow(@PathVariable Long id, LoanForm form,
			Principal principal, RedirectAttributes ra) {
		AppUser me = userService.getByUsername(principal.getName());
		try {
			loanService.borrow(id, me.getId(), form.dueDate());
			ra.addFlashAttribute("message", "貸し出しました");
		} catch (ItemNotAvailableException | ItemReservedException | InvalidDueDateException e) {
			String msg = e.getMessage();
			ra.addFlashAttribute("error", msg);
		} catch (ObjectOptimisticLockingFailureException e) {
			// 同時に借りようとして、相手が先に確定した。こちらの変更は丸ごと取り消されている
			log.warn("同時更新で貸出を取り消しました: itemId={} userId={}", id, me.getId());
			ra.addFlashAttribute("error", CONFLICT_MESSAGE);
		}
		return "redirect:/items/" + id;
	}

	@PostMapping("/loans/{id}/return")
	public String giveBack(@PathVariable Long id, @RequestParam Long itemId,
			Principal principal, RedirectAttributes ra) {
		AppUser me = userService.getByUsername(principal.getName());
		try {
			loanService.giveBack(id, me);
			ra.addFlashAttribute("message", "返却しました");
		} catch (LoanAlreadyReturnedException e) {
			String msg = e.getMessage();
			ra.addFlashAttribute("error", msg);
		}
		return "redirect:/items/" + itemId;
	}

}
