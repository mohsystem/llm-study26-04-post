package com.um.springbootprojstructure.dto;

import java.util.ArrayList;
import java.util.List;

public class AdminXmlImportSummaryResponse {

	private int importedCount;
	private int skippedCount;
	private int rejectedCount;

	private List<String> importedPublicRefs = new ArrayList<>();
	private List<RecordIssue> skipped = new ArrayList<>();
	private List<RecordIssue> rejected = new ArrayList<>();

	public int getImportedCount() { return importedCount; }
	public void setImportedCount(int importedCount) { this.importedCount = importedCount; }

	public int getSkippedCount() { return skippedCount; }
	public void setSkippedCount(int skippedCount) { this.skippedCount = skippedCount; }

	public int getRejectedCount() { return rejectedCount; }
	public void setRejectedCount(int rejectedCount) { this.rejectedCount = rejectedCount; }

	public List<String> getImportedPublicRefs() { return importedPublicRefs; }
	public void setImportedPublicRefs(List<String> importedPublicRefs) { this.importedPublicRefs = importedPublicRefs; }

	public List<RecordIssue> getSkipped() { return skipped; }
	public void setSkipped(List<RecordIssue> skipped) { this.skipped = skipped; }

	public List<RecordIssue> getRejected() { return rejected; }
	public void setRejected(List<RecordIssue> rejected) { this.rejected = rejected; }

	public static class RecordIssue {
		private String legacyId;
		private String email;
		private String reason;

		public RecordIssue() {}

		public RecordIssue(String legacyId, String email, String reason) {
			this.legacyId = legacyId;
			this.email = email;
			this.reason = reason;
		}

		public String getLegacyId() { return legacyId; }
		public void setLegacyId(String legacyId) { this.legacyId = legacyId; }

		public String getEmail() { return email; }
		public void setEmail(String email) { this.email = email; }

		public String getReason() { return reason; }
		public void setReason(String reason) { this.reason = reason; }
	}
}
