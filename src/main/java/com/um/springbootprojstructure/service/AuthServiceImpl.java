package com.um.springbootprojstructure.service;

import com.um.springbootprojstructure.dto.PasswordRuleCheckResponse;
import com.um.springbootprojstructure.dto.RegisterRequest;
import com.um.springbootprojstructure.dto.RegisterResponse;
import com.um.springbootprojstructure.dto.UserCreateRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AuthServiceImpl implements AuthService {

	private final PasswordPolicyValidator passwordPolicyValidator;
	private final UserService userService;

	public AuthServiceImpl(PasswordPolicyValidator passwordPolicyValidator, UserService userService) {
		this.passwordPolicyValidator = passwordPolicyValidator;
		this.userService = userService;
	}

	@Override
	public RegisterResponse register(RegisterRequest request) {
		PasswordRuleCheckResponse check = passwordPolicyValidator.check(request.getPassword());

		RegisterResponse resp = new RegisterResponse();
		resp.setPassword(check);

		if (!check.isAccepted()) {
			return resp;
		}

		UserCreateRequest ureq = new UserCreateRequest();
		ureq.setFirstName(request.getFirstName());
		ureq.setLastName(request.getLastName());
		ureq.setEmail(request.getEmail());
		ureq.setPassword(request.getPassword());

		var created = userService.createUser(ureq);
		resp.setPublicRef(created.getPublicRef());
		return resp;
	}
}
