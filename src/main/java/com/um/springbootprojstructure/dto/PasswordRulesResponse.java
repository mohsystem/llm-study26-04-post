package com.um.springbootprojstructure.dto;

import java.time.Instant;

public class PasswordRulesResponse {

	private Integer minLength;
	private Integer maxLength;

	private Boolean requireUppercase;
	private Boolean requireLowercase;
	private Boolean requireDigit;
	private Boolean requireSpecial;
	private Boolean disallowWhitespace;

	private Instant updatedAt;

	public Integer getMinLength() { return minLength; }
	public void setMinLength(Integer minLength) { this.minLength = minLength; }

	public Integer getMaxLength() { return maxLength; }
	public void setMaxLength(Integer maxLength) { this.maxLength = maxLength; }

	public Boolean getRequireUppercase() { return requireUppercase; }
	public void setRequireUppercase(Boolean requireUppercase) { this.requireUppercase = requireUppercase; }

	public Boolean getRequireLowercase() { return requireLowercase; }
	public void setRequireLowercase(Boolean requireLowercase) { this.requireLowercase = requireLowercase; }

	public Boolean getRequireDigit() { return requireDigit; }
	public void setRequireDigit(Boolean requireDigit) { this.requireDigit = requireDigit; }

	public Boolean getRequireSpecial() { return requireSpecial; }
	public void setRequireSpecial(Boolean requireSpecial) { this.requireSpecial = requireSpecial; }

	public Boolean getDisallowWhitespace() { return disallowWhitespace; }
	public void setDisallowWhitespace(Boolean disallowWhitespace) { this.disallowWhitespace = disallowWhitespace; }

	public Instant getUpdatedAt() { return updatedAt; }
	public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
}
