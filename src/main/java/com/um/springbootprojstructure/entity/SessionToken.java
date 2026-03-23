package com.um.springbootprojstructure.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

import java.time.Instant;

@Entity
@Table(name = "session_tokens", indexes = {
		@Index(name = "idx_session_token_value", columnList = "token", unique = true),
		@Index(name = "idx_session_token_user", columnList = "user_id")
})
public class SessionToken {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	/**
	 * Security: store only a random opaque token (not derived from user input).
	 * Length sized for URL-safe Base64 tokens.
	 */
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

	/**
	 * Optional: token rotation tracking (helps detect replay).
	 */
	@Column(nullable = true, length = 128)
	private String replacedByToken;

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

	public String getReplacedByToken() { return replacedByToken; }
	public void setReplacedByToken(String replacedByToken) { this.replacedByToken = replacedByToken; }
}
