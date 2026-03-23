package com.um.springbootprojstructure.dto;

import java.time.Instant;
import java.util.List;

public class AdminUserMergeResultResponse {

	private String sourcePublicRef;
	private String targetPublicRef;

	private boolean sourceDeactivated;
	private boolean targetUpdated;

	private List<String> changes;
	private Instant mergedAt;

	public String getSourcePublicRef() { return sourcePublicRef; }
	public void setSourcePublicRef(String sourcePublicRef) { this.sourcePublicRef = sourcePublicRef; }

	public String getTargetPublicRef() { return targetPublicRef; }
	public void setTargetPublicRef(String targetPublicRef) { this.targetPublicRef = targetPublicRef; }

	public boolean isSourceDeactivated() { return sourceDeactivated; }
	public void setSourceDeactivated(boolean sourceDeactivated) { this.sourceDeactivated = sourceDeactivated; }

	public boolean isTargetUpdated() { return targetUpdated; }
	public void setTargetUpdated(boolean targetUpdated) { this.targetUpdated = targetUpdated; }

	public List<String> getChanges() { return changes; }
	public void setChanges(List<String> changes) { this.changes = changes; }

	public Instant getMergedAt() { return mergedAt; }
	public void setMergedAt(Instant mergedAt) { this.mergedAt = mergedAt; }
}
