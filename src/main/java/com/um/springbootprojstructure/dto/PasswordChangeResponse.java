package com.um.springbootprojstructure.dto;

public class PasswordChangeResponse {
	private PasswordRuleCheckResponse password;

	public PasswordRuleCheckResponse getPassword() { return password; }
	public void setPassword(PasswordRuleCheckResponse password) { this.password = password; }
}
