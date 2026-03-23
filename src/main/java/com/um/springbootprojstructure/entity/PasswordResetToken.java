package com.um.springbootprojstructure.entity;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "password_reset_tokens", indexes = {
		@Index(name = "idx_pwd_reset_token_value", columnList = "token", unique = true),
		@Index(name = "idx_pwd_reset_token_user", columnList = "user_id")
})
public class PasswordResetToken {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, unique = true, length = 128)
	private String token;

	@ManyToOne(optional = false, fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id", nullable = false)
	private User user;

	@Column(nullable = false)
	private boolean active = true;

	@Column(nullable = false, updatable = false)
	private Instant createdAt;

	@Column(nullable = false)
	private Instant expiresAt;

	@PrePersist
	void onCreate() {
		this.createdAt = Instant.now();
	}

	public Long getId() { return id; }

	public String getToken() { return token; }
	public void setToken(String token) { this.token = token; }

	public User getUser() { return user; }
	public void setUser(User user) { this.user = user; }

	public boolean isActive() { return active; }
	public void setActive(boolean active) { this.active = active; }

	public Instant getCreatedAt() { return createdAt; }

	public Instant getExpiresAt() { return expiresAt; }
	public void setExpiresAt(Instant expiresAt) { this.expiresAt = expiresAt; }
}
