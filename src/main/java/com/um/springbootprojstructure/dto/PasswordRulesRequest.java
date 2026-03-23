package com.um.springbootprojstructure.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class PasswordRulesRequest {

	@NotNull
	@Min(8)
	@Max(128)
	private Integer minLength;

	@NotNull
	@Min(8)
	@Max(128)
	private Integer maxLength;

	@NotNull
	private Boolean requireUppercase;

	@NotNull
	private Boolean requireLowercase;

	@NotNull
	private Boolean requireDigit;

	@NotNull
	private Boolean requireSpecial;

	@NotNull
	private Boolean disallowWhitespace;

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
}
