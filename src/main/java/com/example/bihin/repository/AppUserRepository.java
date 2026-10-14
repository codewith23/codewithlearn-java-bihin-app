package com.example.bihin.repository;

import java.util.Optional;

import com.example.bihin.domain.AppUser;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {

	// ログインのとき、入力された利用者名で探す
	Optional<AppUser> findByUsername(String username);

}
