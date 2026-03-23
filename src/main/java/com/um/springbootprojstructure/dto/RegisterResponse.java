package com.um.springbootprojstructure.dto;

public class RegisterResponse {
	private PasswordRuleCheckResponse password;

	/**
	 * If accepted: contains created publicRef.
	 * If rejected: null.
	 */
	private String publicRef;

	public PasswordRuleCheckResponse getPassword() { return password; }
	public void setPassword(PasswordRuleCheckResponse password) { this.password = password; }

	public String getPublicRef() { return publicRef; }
	public void setPublicRef(String publicRef) { this.publicRef = publicRef; }
}
