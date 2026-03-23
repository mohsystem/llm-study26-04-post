package com.um.springbootprojstructure.dto;

import com.um.springbootprojstructure.entity.Role;

import java.util.Set;

public class AdminUserRoleResponse {
	private Long userId;
	private String publicRef;
	private Set<Role> roles;

	public Long getUserId() { return userId; }
	public void setUserId(Long userId) { this.userId = userId; }

	public String getPublicRef() { return publicRef; }
	public void setPublicRef(String publicRef) { this.publicRef = publicRef; }

	public Set<Role> getRoles() { return roles; }
	public void setRoles(Set<Role> roles) { this.roles = roles; }
}
