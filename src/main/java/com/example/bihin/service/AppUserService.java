package com.example.bihin.service;

import java.util.List;
import java.util.Optional;

import com.example.bihin.domain.AppUser;
import com.example.bihin.repository.AppUserRepository;

import org.springframework.data.domain.Sort;
import org.springframework.security.access.prepost.PreAuthorize;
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

	// ログに残すための、利用者の内部の番号（名前は返さない）。見つからなければ空
	public Optional<Long> findIdByUsername(String username) {
		return users.findByUsername(username).map(AppUser::getId);
	}

	@PreAuthorize("hasRole('ADMIN')")
	public List<AppUser> all() {
		return users.findAll(Sort.by("id"));
	}

	// 権限を変える。@PreAuthorize: 管理者でなければ、メソッドに入る前に止める
	@PreAuthorize("hasRole('ADMIN')")
	public AppUser changeRole(Long userId, String role, AppUser actor) {
		// 画面のボタンは USER か ADMIN しか送らないが、要求は直接送れる。決めた値以外は受け付けない
		if (!"USER".equals(role) && !"ADMIN".equals(role)) {
			throw new InvalidRoleException();
		}
		// 自分の権限を外して、管理者がだれもいなくなるのを防ぐ
		if (actor.getId().equals(userId)) {
			throw new OwnRoleChangeException();
		}
		AppUser user = users.findById(userId).orElseThrow();
		user.setRole(role);
		return user;
	}

}
