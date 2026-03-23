package com.um.springbootprojstructure.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RefreshTokenRequest {

	@NotBlank
	@Size(min = 20, max = 200)
	private String sessionToken;

	public String getSessionToken() { return sessionToken; }
	public void setSessionToken(String sessionToken) { this.sessionToken = sessionToken; }
}
