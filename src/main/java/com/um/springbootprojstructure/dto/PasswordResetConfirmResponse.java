package com.um.springbootprojstructure.dto;

public class PasswordResetConfirmResponse {
	private boolean accepted;
	private PasswordRuleCheckResponse password;

	public boolean isAccepted() { return accepted; }
	public void setAccepted(boolean accepted) { this.accepted = accepted; }

	public PasswordRuleCheckResponse getPassword() { return password; }
	public void setPassword(PasswordRuleCheckResponse password) { this.password = password; }
}
