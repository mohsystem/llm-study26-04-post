package com.um.springbootprojstructure.service;

import com.um.springbootprojstructure.dto.PasswordChangeResponse;
import com.um.springbootprojstructure.dto.PasswordRuleCheckResponse;
import com.um.springbootprojstructure.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PasswordChangeServiceImpl implements PasswordChangeService {

	private final SessionService sessionService;
	private final PasswordPolicyValidator passwordPolicyValidator;
	private final PasswordEncoder passwordEncoder;
	private final UserRepository userRepository;

	public PasswordChangeServiceImpl(SessionService sessionService,
									PasswordPolicyValidator passwordPolicyValidator,
									PasswordEncoder passwordEncoder,
									UserRepository userRepository) {
		this.sessionService = sessionService;
		this.passwordPolicyValidator = passwordPolicyValidator;
		this.passwordEncoder = passwordEncoder;
		this.userRepository = userRepository;
	}

	@Override
	public PasswordChangeResponse changePassword(String sessionToken, String newPassword) {
		PasswordRuleCheckResponse check = passwordPolicyValidator.check(newPassword);

		PasswordChangeResponse resp = new PasswordChangeResponse();
		resp.setPassword(check);

		if (!check.isAccepted()) {
			return resp;
		}

		var user = sessionService.requireActiveUser(sessionToken);
		user.setPasswordHash(passwordEncoder.encode(newPassword));
		userRepository.save(user);

		return resp;
	}
}
