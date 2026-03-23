package com.um.springbootprojstructure.service;

import com.um.springbootprojstructure.dto.AdminUpdateUserRoleRequest;
import com.um.springbootprojstructure.dto.AdminUserRoleResponse;

public interface AdminUserRoleService {
	AdminUserRoleResponse updateRole(Long userId, AdminUpdateUserRoleRequest request);
}
