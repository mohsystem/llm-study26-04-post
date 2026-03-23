package com.um.springbootprojstructure.controller;

import com.um.springbootprojstructure.dto.AdminUpdateUserRoleRequest;
import com.um.springbootprojstructure.dto.AdminUserMergeRequest;
import com.um.springbootprojstructure.dto.AdminUserMergeResultResponse;
import com.um.springbootprojstructure.dto.AdminUserRoleResponse;
import com.um.springbootprojstructure.service.AdminUserRoleService;
import com.um.springbootprojstructure.service.AdminUserService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/users")
public class AdminUserController {

	private final AdminUserService adminUserService;
	private final AdminUserRoleService adminUserRoleService;

	public AdminUserController(AdminUserService adminUserService, AdminUserRoleService adminUserRoleService) {
		this.adminUserService = adminUserService;
		this.adminUserRoleService = adminUserRoleService;
	}

	@PostMapping("/merge")
	@PreAuthorize("hasRole('ADMIN')")
	public AdminUserMergeResultResponse merge(@Valid @RequestBody AdminUserMergeRequest req) {
		return adminUserService.mergeUsers(req);
	}

	@PutMapping("/{id}/role")
	@PreAuthorize("hasRole('ADMIN')")
	public AdminUserRoleResponse updateRole(@PathVariable Long id,
											@Valid @RequestBody AdminUpdateUserRoleRequest req) {
		return adminUserRoleService.updateRole(id, req);
	}
}
