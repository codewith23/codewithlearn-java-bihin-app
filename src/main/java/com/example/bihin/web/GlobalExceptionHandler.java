package com.example.bihin.web;

import java.util.NoSuchElementException;

import org.springframework.http.HttpStatus;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

// すべての Controller に共通の例外の扱い。各 Controller に同じ try / catch を書かずに済む
@ControllerAdvice
public class GlobalExceptionHandler {

	// 無い id（orElseThrow の NoSuchElementException）は「見つからない」＝ 404 として返す
	@ExceptionHandler(NoSuchElementException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public String notFound(Model model) {
		model.addAttribute("status", 404);
		return "error";
	}

	// 同時更新で負けたとき（Controller で個別に扱っていない場面）は 409（競合）として返す
	@ExceptionHandler(ObjectOptimisticLockingFailureException.class)
	@ResponseStatus(HttpStatus.CONFLICT)
	public String conflict(Model model) {
		model.addAttribute("status", 409);
		return "error";
	}

}
