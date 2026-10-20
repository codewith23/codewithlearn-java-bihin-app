package com.example.bihin.domain;

import java.time.LocalDateTime;

import com.example.bihin.config.ClockConfig;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

// 備品。テーブル名は複数形の items（Entity 名と区別するため、明示する）
@Entity
@Table(name = "items")
public class Item {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, length = 50)
	private String name;

	@Column(nullable = false, unique = true, length = 20)
	private String assetCode;

	// 多くの備品が1つのカテゴリに属する（多対一）。LAZY: 使うまで categories を読まない
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "category_id")
	private Category category;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private ItemStatus status = ItemStatus.AVAILABLE;

	@Column(length = 500)
	private String note;

	@Column(nullable = false)
	private LocalDateTime createdAt;

	@Column(nullable = false)
	private LocalDateTime updatedAt;

	// 版番号。UPDATE のたびに JPA が 1 ずつ進める。読んだときの版と違っていたら、その UPDATE は失敗する（楽観ロック）
	@Version
	private Long version;

	// JPA が使う（自分では呼ばない）
	protected Item() {
	}

	public Item(String name, String assetCode, Category category) {
		this.name = name;
		this.assetCode = assetCode;
		this.category = category;
	}

	// INSERT の直前に JPA が呼ぶ
	@PrePersist
	void onCreate() {
		// 動かす機械の時刻帯（Render は UTC）に任せず、業務の時刻帯（日本時間）で記録する
		this.createdAt = LocalDateTime.now(ClockConfig.BUSINESS_ZONE);
		this.updatedAt = this.createdAt;
	}

	// UPDATE の直前に JPA が呼ぶ
	@PreUpdate
	void onUpdate() {
		this.updatedAt = LocalDateTime.now(ClockConfig.BUSINESS_ZONE);
	}

	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAssetCode() {
		return assetCode;
	}

	public void setAssetCode(String assetCode) {
		this.assetCode = assetCode;
	}

	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		this.category = category;
	}

	public ItemStatus getStatus() {
		return status;
	}

	public void setStatus(ItemStatus status) {
		this.status = status;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public Long getVersion() {
		return version;
	}

}
