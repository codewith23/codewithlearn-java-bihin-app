package com.example.bihin.web;

import java.security.Principal;
import java.util.List;

import com.example.bihin.domain.Category;
import com.example.bihin.domain.ItemStatus;
import com.example.bihin.service.AppUserService;
import com.example.bihin.service.CategoryNotFoundException;
import com.example.bihin.service.DuplicateAssetCodeException;
import com.example.bihin.service.InvalidStatusChangeException;
import com.example.bihin.service.ItemInUseException;
import com.example.bihin.service.ItemService;
import com.example.bihin.service.LoanService;
import com.example.bihin.service.ReservationService;
import com.example.bihin.service.TodayService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ItemController {

	static final String EDIT_CONFLICT_MESSAGE = "ほかの人が先にこの備品を更新しました。入力した内容は保存していません。いまの状態を確かめてから、もう一度編集してください";

	private final ItemService itemService;

	private final LoanService loanService;

	private final ReservationService reservationService;

	private final AppUserService userService;

	private final TodayService todayService;

	public ItemController(ItemService itemService, LoanService loanService,
			ReservationService reservationService, AppUserService userService, TodayService todayService) {
		this.itemService = itemService;
		this.loanService = loanService;
		this.reservationService = reservationService;
		this.userService = userService;
		this.todayService = todayService;
	}

	// どのハンドラの画面にも「状態の選択肢」を渡す（select 用）
	@ModelAttribute("statuses")
	public ItemStatus[] statuses() {
		return ItemStatus.values();
	}

	@ModelAttribute("categories")
	public List<Category> categories() {
		return itemService.allCategories();
	}

	// 例: /items?q=カメラ&status=AVAILABLE&page=0&size=10&sort=name,asc
	@GetMapping("/items")
	public String list(@RequestParam(defaultValue = "") String q,
			@RequestParam(required = false) ItemStatus status,
			@PageableDefault(size = 10, sort = "id") Pageable pageable, Model model) {
		model.addAttribute("page", itemService.search(q, status, pageable));
		model.addAttribute("q", q);
		model.addAttribute("status", status);
		return "items/list";
	}

	@GetMapping("/items/{id}")
	public String detail(@PathVariable Long id, Principal principal, Model model) {
		// me: 「返却する」「取り消す」を本人か管理者にだけ出すために渡す
		model.addAttribute("me", userService.getByUsername(principal.getName()));
		model.addAttribute("item", itemService.get(id));
		model.addAttribute("currentLoan", loanService.currentLoanOf(id).orElse(null));
		model.addAttribute("loans", loanService.historyOf(id));
		model.addAttribute("reservations", reservationService.activeOf(id));
		model.addAttribute("today", todayService.today());
		model.addAttribute("defaultDueDate", loanService.defaultDueDate());
		return "items/detail";
	}

	@GetMapping("/items/new")
	public String newForm(Model model) {
		model.addAttribute("form", new ItemForm());
		return "items/form";
	}

	// POST → Redirect → GET（PRG）。再読み込みで二重登録させない
	@PostMapping("/items")
	public String create(@Valid @ModelAttribute("form") ItemForm form, BindingResult result,
			RedirectAttributes redirect) {
		if (result.hasErrors()) {
			return "items/form";
		}
		try {
			itemService.create(form.getName(), form.getAssetCode(), form.getCategoryId(), form.getStatus(),
					form.getNote());
		} catch (InvalidStatusChangeException e) {
			// Service が止めた理由を、状態の欄のエラーとして画面に出す
			result.rejectValue("status", "invalid", e.getMessage());
			return "items/form";
		} catch (DuplicateAssetCodeException e) {
			result.rejectValue("assetCode", "duplicate", e.getMessage());
			return "items/form";
		} catch (CategoryNotFoundException e) {
			result.rejectValue("categoryId", "notFound", e.getMessage());
			return "items/form";
		}
		redirect.addFlashAttribute("message", "登録しました");
		return "redirect:/items";
	}

	@GetMapping("/items/{id}/edit")
	public String editForm(@PathVariable Long id, Model model) {
		model.addAttribute("form", new ItemForm(itemService.get(id)));
		model.addAttribute("id", id);
		return "items/form";
	}

	@PostMapping("/items/{id}")
	public String update(@PathVariable Long id, @Valid @ModelAttribute("form") ItemForm form,
			BindingResult result, Model model, RedirectAttributes redirect) {
		if (result.hasErrors()) {
			model.addAttribute("id", id);
			return "items/form";
		}
		try {
			itemService.update(id, form.getName(), form.getAssetCode(), form.getCategoryId(), form.getStatus(),
					form.getNote(), form.getVersion());
		} catch (ObjectOptimisticLockingFailureException e) {
			// 編集画面を開いている間に、ほかの人が先に更新した（編集・貸出・返却・予約のどれか）。上書きせず、いまの状態の詳細へ戻す
			redirect.addFlashAttribute("error", EDIT_CONFLICT_MESSAGE);
			return "redirect:/items/" + id;
		} catch (InvalidStatusChangeException e) {
			result.rejectValue("status", "invalid", e.getMessage());
			model.addAttribute("id", id);
			return "items/form";
		} catch (DuplicateAssetCodeException e) {
			result.rejectValue("assetCode", "duplicate", e.getMessage());
			model.addAttribute("id", id);
			return "items/form";
		} catch (CategoryNotFoundException e) {
			result.rejectValue("categoryId", "notFound", e.getMessage());
			model.addAttribute("id", id);
			return "items/form";
		}
		redirect.addFlashAttribute("message", "更新しました");
		return "redirect:/items/" + id;
	}

	@PostMapping("/items/{id}/delete")
	public String delete(@PathVariable Long id, RedirectAttributes redirect) {
		try {
			itemService.delete(id);
		} catch (ItemInUseException e) {
			redirect.addFlashAttribute("error", e.getMessage());
			return "redirect:/items/" + id;
		}
		redirect.addFlashAttribute("message", "削除しました");
		return "redirect:/items";
	}

}
