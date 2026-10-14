package com.example.bihin.web;

import java.security.Principal;

import com.example.bihin.domain.AppUser;
import com.example.bihin.service.AppUserService;
import com.example.bihin.service.InvalidRoleException;
import com.example.bihin.service.OwnRoleChangeException;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

// 利用者管理（管理者だけ）。/admin/** は SecurityConfig で管理者に限っている
@Controller
public class AdminUserController {

	private final AppUserService userService;

	public AdminUserController(AppUserService userService) {
		this.userService = userService;
	}

	@GetMapping("/admin/users")
	public String list(Principal principal, Model model) {
		model.addAttribute("me", userService.getByUsername(principal.getName()));
		model.addAttribute("users", userService.all());
		return "admin/users";
	}

	@PostMapping("/admin/users/{id}/role")
	public String changeRole(@PathVariable Long id, @RequestParam String role,
			Principal principal, RedirectAttributes ra) {
		AppUser me = userService.getByUsername(principal.getName());
		try {
			AppUser changed = userService.changeRole(id, role, me);
			ra.addFlashAttribute("message", changed.getDisplayName() + " さんの権限を変更しました");
		} catch (OwnRoleChangeException | InvalidRoleException e) {
			// 利用者が直せる失敗なので、500 のエラーの画面ではなく、理由を付けて元の画面へ戻す
			ra.addFlashAttribute("error", e.getMessage());
		}
		return "redirect:/admin/users";
	}

}
