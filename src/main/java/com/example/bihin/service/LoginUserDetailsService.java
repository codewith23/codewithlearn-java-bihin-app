package com.example.bihin.service;

import com.example.bihin.domain.AppUser;
import com.example.bihin.repository.AppUserRepository;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

// ログインのときに Spring Security が呼ぶ。「利用者名から利用者を探して渡す」のが役目
// パスワードの照合は、ここで渡したハッシュを使って Spring Security が行う
@Service
public class LoginUserDetailsService implements UserDetailsService {

	private final AppUserRepository users;

	public LoginUserDetailsService(AppUserRepository users) {
		this.users = users;
	}

	@Override
	public UserDetails loadUserByUsername(String username) {
		AppUser user = users.findByUsername(username)
			.orElseThrow(() -> new UsernameNotFoundException(username));
		return User.withUsername(user.getUsername())
			.password(user.getPasswordHash())
			.roles(user.getRole())
			.build();
	}

}
