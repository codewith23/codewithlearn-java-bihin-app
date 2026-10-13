package com.example.bihin.web;

import java.util.List;

import com.example.bihin.domain.ItemStatus;
import com.example.bihin.service.ItemService;

import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// 画面とは別の入口。@RestController は、戻り値をテンプレート名ではなく「返すデータそのもの」として扱い、JSON にする
@RestController
public class ItemApiController {

	private final ItemService itemService;

	public ItemApiController(ItemService itemService) {
		this.itemService = itemService;
	}

	// 例: /api/items?q=カメラ&status=AVAILABLE 。画面の一覧と同じ Service を使う
	@GetMapping("/api/items")
	public List<ItemResponse> list(@RequestParam(defaultValue = "") String q,
			@RequestParam(required = false) ItemStatus status,
			@PageableDefault(size = 100, sort = "id") Pageable pageable) {
		return itemService.search(q, status, pageable)
			.map(ItemResponse::from)
			.getContent();
	}

}
