package com.um.springbootprojstructure.entity;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "password_rules")
public class PasswordRules {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private int minLength;

	@Column(nullable = false)
	private int maxLength;

	@Column(nullable = false)
	private boolean requireUppercase;

	@Column(nullable = false)
	private boolean requireLowercase;

	@Column(nullable = false)
	private boolean requireDigit;

	@Column(nullable = false)
	private boolean requireSpecial;

	/**
	 * If true: disallow whitespace in passwords.
	 */
	@Column(nullable = false)
	private boolean disallowWhitespace;

	@Column(nullable = false, updatable = false)
	private Instant createdAt;

	@Column(nullable = false)
	private Instant updatedAt;

	@PrePersist
	void onCreate() {
		Instant now = Instant.now();
		this.createdAt = now;
		this.updatedAt = now;
	}

	@PreUpdate
	void onUpdate() {
		this.updatedAt = Instant.now();
	}

	public Long getId() { return id; }

	public int getMinLength() { return minLength; }
	public void setMinLength(int minLength) { this.minLength = minLength; }

	public int getMaxLength() { return maxLength; }
	public void setMaxLength(int maxLength) { this.maxLength = maxLength; }

	public boolean isRequireUppercase() { return requireUppercase; }
	public void setRequireUppercase(boolean requireUppercase) { this.requireUppercase = requireUppercase; }

	public boolean isRequireLowercase() { return requireLowercase; }
	public void setRequireLowercase(boolean requireLowercase) { this.requireLowercase = requireLowercase; }

	public boolean isRequireDigit() { return requireDigit; }
	public void setRequireDigit(boolean requireDigit) { this.requireDigit = requireDigit; }

	public boolean isRequireSpecial() { return requireSpecial; }
	public void setRequireSpecial(boolean requireSpecial) { this.requireSpecial = requireSpecial; }

	public boolean isDisallowWhitespace() { return disallowWhitespace; }
	public void setDisallowWhitespace(boolean disallowWhitespace) { this.disallowWhitespace = disallowWhitespace; }

	public Instant getCreatedAt() { return createdAt; }
	public Instant getUpdatedAt() { return updatedAt; }
}
