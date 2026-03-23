package com.um.springbootprojstructure.dto;

import java.time.Instant;

public class SessionTokenResponse {
	private String sessionToken;
	private Instant expiresAt;

	public String getSessionToken() { return sessionToken; }
	public void setSessionToken(String sessionToken) { this.sessionToken = sessionToken; }

	public Instant getExpiresAt() { return expiresAt; }
	public void setExpiresAt(Instant expiresAt) { this.expiresAt = expiresAt; }
}
