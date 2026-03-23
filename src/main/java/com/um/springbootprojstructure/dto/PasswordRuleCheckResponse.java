package com.um.springbootprojstructure.dto;

import java.util.ArrayList;
import java.util.List;

public class PasswordRuleCheckResponse {
	private boolean accepted;
	private List<String> reasons = new ArrayList<>();

	public PasswordRuleCheckResponse() {}

	public PasswordRuleCheckResponse(boolean accepted, List<String> reasons) {
		this.accepted = accepted;
		this.reasons = reasons == null ? new ArrayList<>() : reasons;
	}

	public static PasswordRuleCheckResponse accepted() {
		return new PasswordRuleCheckResponse(true, List.of());
	}

	public static PasswordRuleCheckResponse rejected(List<String> reasons) {
		return new PasswordRuleCheckResponse(false, reasons);
	}

	public boolean isAccepted() { return accepted; }
	public void setAccepted(boolean accepted) { this.accepted = accepted; }

	public List<String> getReasons() { return reasons; }
	public void setReasons(List<String> reasons) { this.reasons = reasons; }
}
