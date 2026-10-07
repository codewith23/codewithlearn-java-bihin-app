package com.example.bihin;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ItemController {

	// この回は固定の4件。DB は第8回でつなぐ
	private final List<Item> items = List.of(
			new Item(1L, "プロジェクター", "PJ-001"),
			new Item(2L, "デジタルカメラ", "CAM-001"),
			new Item(3L, "電動ドライバー", "TOOL-001"),
			new Item(4L, "三脚", "CAM-002"));

	@GetMapping("/items")
	public String list(@RequestParam(defaultValue = "") String q, Model model) {
		List<Item> found = items.stream()
			.filter(item -> item.getName().contains(q))
			.toList();
		model.addAttribute("items", found);
		model.addAttribute("q", q);
		return "items/list";
	}

	@GetMapping("/items/{id}")
	public String detail(@PathVariable Long id, Model model) {
		Item item = items.stream()
			.filter(i -> i.getId().equals(id))
			.findFirst()
			.orElseThrow();
		model.addAttribute("item", item);
		return "items/detail";
	}

}
