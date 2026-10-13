package com.example.bihin.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// 利用者。クラス名は User だと DB の予約語とぶつかりやすいので AppUser。テーブルは users
@Entity
@Table(name = "users")
public class AppUser {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, unique = true, length = 30)
	private String username;

	@Column(nullable = false, length = 50)
	private String displayName;

	// パスワードそのものは保存しない。BCrypt のハッシュ（60文字）だけを持つ
	@Column(length = 100)
	private String passwordHash;

	// "USER" か "ADMIN"
	@Column(nullable = false, length = 10)
	private String role;

	protected AppUser() {
	}

	public AppUser(String username, String displayName, String role) {
		this.username = username;
		this.displayName = displayName;
		this.role = role;
	}

	public Long getId() {
		return id;
	}

	public String getUsername() {
		return username;
	}

	public String getDisplayName() {
		return displayName;
	}

	public String getPasswordHash() {
		return passwordHash;
	}

	public void setPasswordHash(String passwordHash) {
		this.passwordHash = passwordHash;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public boolean isAdmin() {
		return "ADMIN".equals(role);
	}

}
