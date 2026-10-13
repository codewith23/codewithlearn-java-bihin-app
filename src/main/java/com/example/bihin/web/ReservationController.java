package com.example.bihin.web;

import java.security.Principal;

import com.example.bihin.domain.AppUser;
import com.example.bihin.service.AppUserService;
import com.example.bihin.service.InvalidReservationException;
import com.example.bihin.service.ItemService;
import com.example.bihin.service.ReservationOverlapException;
import com.example.bihin.service.ReservationService;
import com.example.bihin.service.TodayService;

import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ReservationController {

	private final ReservationService reservationService;

	private final ItemService itemService;

	private final AppUserService userService;

	private final TodayService todayService;

	public ReservationController(ReservationService reservationService, ItemService itemService,
			AppUserService userService, TodayService todayService) {
		this.reservationService = reservationService;
		this.itemService = itemService;
		this.userService = userService;
		this.todayService = todayService;
	}

	@GetMapping("/items/{id}/reservations/new")
	public String newForm(@PathVariable Long id, Model model) {
		model.addAttribute("item", itemService.get(id));
		model.addAttribute("reservations", reservationService.activeOf(id));
		model.addAttribute("today", todayService.today());
		return "reservations/form";
	}

	// 成功したら詳細へ、ルール違反なら理由を付けて予約画面へ戻す
	@PostMapping("/items/{id}/reservations")
	public String reserve(@PathVariable Long id, ReservationForm form,
			Principal principal, RedirectAttributes ra) {
		AppUser me = userService.getByUsername(principal.getName());
		try {
			reservationService.reserve(id, me.getId(), form.startDate(), form.endDate());
			ra.addFlashAttribute("message", "予約しました");
			return "redirect:/items/" + id;
		} catch (ReservationOverlapException | InvalidReservationException e) {
			ra.addFlashAttribute("error", e.getMessage());
			return "redirect:/items/" + id + "/reservations/new";
		} catch (ObjectOptimisticLockingFailureException e) {
			ra.addFlashAttribute("error", LoanController.CONFLICT_MESSAGE);
			return "redirect:/items/" + id + "/reservations/new";
		}
	}

	@PostMapping("/reservations/{id}/cancel")
	public String cancel(@PathVariable Long id, @RequestParam Long itemId,
			Principal principal, RedirectAttributes ra) {
		AppUser me = userService.getByUsername(principal.getName());
		try {
			reservationService.cancel(id, me);
			ra.addFlashAttribute("message", "予約を取り消しました");
		} catch (InvalidReservationException e) {
			ra.addFlashAttribute("error", e.getMessage());
		}
		return "redirect:/items/" + itemId;
	}

}
