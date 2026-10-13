package com.example.bihin.web;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.flash;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.bihin.config.SecurityConfig;
import com.example.bihin.domain.AppUser;
import com.example.bihin.domain.Item;
import com.example.bihin.service.AppUserService;
import com.example.bihin.service.LoanService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

// 同時更新で負けた側の画面。競合そのものは ConcurrencyTest で起こし、ここでは「起きたら何を出すか」だけを確かめる
@WebMvcTest(LoanController.class)
@Import(SecurityConfig.class)
class ConflictScreenTest {

	@Autowired
	MockMvc mockMvc;

	@MockitoBean
	LoanService loanService;

	@MockitoBean
	AppUserService userService;

	@Test
	@WithMockUser(username = "sato")
	void 同時に借りて負けた側には理由を出して詳細へ戻す() throws Exception {
		when(userService.getByUsername("sato")).thenReturn(new AppUser("sato", "佐藤", "USER"));
		when(loanService.borrow(any(), any(), any()))
			.thenThrow(new ObjectOptimisticLockingFailureException(Item.class, 1L));

		mockMvc.perform(post("/items/1/loans").with(csrf()))
			.andExpect(status().is3xxRedirection())
			.andExpect(redirectedUrl("/items/1"))
			.andExpect(flash().attribute("error", "ほかの人が先にこの備品を更新しました。いまの状態を確かめてから、もう一度お試しください"));
	}

}
