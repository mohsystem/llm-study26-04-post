package com.um.springbootprojstructure.dto;

import com.um.springbootprojstructure.entity.Role;
import jakarta.validation.constraints.NotNull;

public class AdminUpdateUserRoleRequest {

	/**
	 * Security: explicit allowlist via enum Role; prevents arbitrary role strings.
	 */
	@NotNull
	private Role role;

	/**
	 * If true => grant role; if false => revoke role.
	 */
	@NotNull
	private Boolean granted;

	public Role getRole() { return role; }
	public void setRole(Role role) { this.role = role; }

	public Boolean getGranted() { return granted; }
	public void setGranted(Boolean granted) { this.granted = granted; }
}
