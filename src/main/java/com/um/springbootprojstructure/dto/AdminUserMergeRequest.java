package com.um.springbootprojstructure.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AdminUserMergeRequest {

	@NotBlank
	@Size(max = 80)
	private String sourcePublicRef;

	@NotBlank
	@Size(max = 80)
	private String targetPublicRef;

	/**
	 * If true, and if the target is inactive but source is active, activate target.
	 * Default false for conservative behavior.
	 */
	private Boolean activateTargetIfSourceActive;

	public String getSourcePublicRef() { return sourcePublicRef; }
	public void setSourcePublicRef(String sourcePublicRef) { this.sourcePublicRef = sourcePublicRef; }

	public String getTargetPublicRef() { return targetPublicRef; }
	public void setTargetPublicRef(String targetPublicRef) { this.targetPublicRef = targetPublicRef; }

	public Boolean getActivateTargetIfSourceActive() { return activateTargetIfSourceActive; }
	public void setActivateTargetIfSourceActive(Boolean activateTargetIfSourceActive) {
		this.activateTargetIfSourceActive = activateTargetIfSourceActive;
	}
}
