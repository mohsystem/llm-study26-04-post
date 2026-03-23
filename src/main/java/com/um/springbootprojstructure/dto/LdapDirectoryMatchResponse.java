package com.um.springbootprojstructure.dto;

import java.util.HashMap;
import java.util.Map;

public class LdapDirectoryMatchResponse {

	private boolean matched;
	private String dn;

	/**
	 * Returned attributes are limited/allowlisted by the service.
	 */
	private Map<String, Object> attributes = new HashMap<>();

	public boolean isMatched() { return matched; }
	public void setMatched(boolean matched) { this.matched = matched; }

	public String getDn() { return dn; }
	public void setDn(String dn) { this.dn = dn; }

	public Map<String, Object> getAttributes() { return attributes; }
	public void setAttributes(Map<String, Object> attributes) { this.attributes = attributes; }
}
