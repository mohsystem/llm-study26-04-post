package com.um.springbootprojstructure.dto;

public class PasswordResetRequestResponse {
	private boolean accepted;

	public PasswordResetRequestResponse() {}
	public PasswordResetRequestResponse(boolean accepted) { this.accepted = accepted; }

	public boolean isAccepted() { return accepted; }
	public void setAccepted(boolean accepted) { this.accepted = accepted; }
}
