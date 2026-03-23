package com.um.springbootprojstructure.service;

import com.um.springbootprojstructure.dto.AdminUpdateUserRoleRequest;
import com.um.springbootprojstructure.dto.AdminUserRoleResponse;
import com.um.springbootprojstructure.entity.Role;
import com.um.springbootprojstructure.entity.User;
import com.um.springbootprojstructure.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AdminUserRoleServiceImpl implements AdminUserRoleService {

	private final UserRepository userRepository;

	public AdminUserRoleServiceImpl(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	@Override
	public AdminUserRoleResponse updateRole(Long userId, AdminUpdateUserRoleRequest request) {
		if (userId == null || userId <= 0) throw new IllegalArgumentException("Invalid user id");
		if (request == null) throw new IllegalArgumentException("Request is required");
		if (request.getRole() == null) throw new IllegalArgumentException("Role is required");
		if (request.getGranted() == null) throw new IllegalArgumentException("Granted is required");

		User user = userRepository.findById(userId)
				.orElseThrow(() -> new IllegalArgumentException("User not found: " + userId));

		Role role = request.getRole();
		boolean granted = request.getGranted();

		if (!granted && user.getRoles().size() == 1 && user.getRoles().contains(role)) {
			throw new IllegalArgumentException("Cannot revoke the last role from a user");
		}

		boolean changed;
		if (granted) {
			changed = user.getRoles().add(role);
		} else {
			changed = user.getRoles().remove(role);
		}

		if (changed) {
			userRepository.save(user);
		}

		AdminUserRoleResponse resp = new AdminUserRoleResponse();
		resp.setUserId(user.getId());
		resp.setPublicRef(user.getPublicRef());
		resp.setRoles(user.getRoles());
		return resp;
	}
}
