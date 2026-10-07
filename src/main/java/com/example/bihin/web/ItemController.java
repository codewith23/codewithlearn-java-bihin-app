package com.example.bihin.web;

import com.example.bihin.service.ItemService;

import jakarta.validation.Valid;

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

	private final ItemService itemService;

	public ItemController(ItemService itemService) {
		this.itemService = itemService;
	}

	@GetMapping("/items")
	public String list(@RequestParam(defaultValue = "") String q, Model model) {
		model.addAttribute("items", itemService.search(q));
		model.addAttribute("q", q);
		return "items/list";
	}

	@GetMapping("/items/{id}")
	public String detail(@PathVariable Long id, Model model) {
		model.addAttribute("item", itemService.get(id));
		return "items/detail";
	}

	@GetMapping("/items/new")
	public String newForm(Model model) {
		model.addAttribute("form", new ItemForm());
		return "items/new";
	}

	// POST → Redirect → GET（PRG）。再読み込みで二重登録させない
	@PostMapping("/items")
	public String create(@Valid @ModelAttribute("form") ItemForm form, BindingResult result,
			RedirectAttributes redirect) {
		if (result.hasErrors()) {
			return "items/new";
		}
		itemService.create(form.getName(), form.getAssetCode());
		redirect.addFlashAttribute("message", "登録しました");
		return "redirect:/items";
	}

}
