package com.example.bihin.service;

import com.example.bihin.domain.AppUser;
import com.example.bihin.repository.AppUserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// 利用者に関する業務の入口
@Service
@Transactional
public class AppUserService {

	private final AppUserRepository users;

	public AppUserService(AppUserRepository users) {
		this.users = users;
	}

	// ログイン中の利用者名（principal.getName()）から、利用者の記録を取り出す
	public AppUser getByUsername(String username) {
		return users.findByUsername(username).orElseThrow();
	}

}
