package com.um.springbootprojstructure.service;

import com.um.springbootprojstructure.dto.PasswordResetConfirmResponse;
import com.um.springbootprojstructure.dto.PasswordResetRequestResponse;
import com.um.springbootprojstructure.entity.PasswordResetToken;
import com.um.springbootprojstructure.repository.PasswordResetTokenRepository;
import com.um.springbootprojstructure.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;

@Service
@Transactional
public class PasswordResetServiceImpl implements PasswordResetService {

	private final UserRepository userRepository;
	private final PasswordResetTokenRepository tokenRepository;
	private final TokenGenerator tokenGenerator;
	private final PasswordPolicyValidator passwordPolicyValidator;
	private final PasswordEncoder passwordEncoder;

	private final Clock clock = Clock.systemUTC();
	private static final Duration RESET_TTL = Duration.ofMinutes(30);

	public PasswordResetServiceImpl(UserRepository userRepository,
								   PasswordResetTokenRepository tokenRepository,
								   TokenGenerator tokenGenerator,
								   PasswordPolicyValidator passwordPolicyValidator,
								   PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.tokenRepository = tokenRepository;
		this.tokenGenerator = tokenGenerator;
		this.passwordPolicyValidator = passwordPolicyValidator;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	public PasswordResetRequestResponse requestReset(String email) {
		var resp = new PasswordResetRequestResponse(true);

		if (email == null || email.isBlank()) {
			return resp;
		}

		userRepository.findByEmail(email.trim()).ifPresent(user -> {
			if (!user.isActive()) return;

			var t = new PasswordResetToken();
			t.setToken(tokenGenerator.newOpaqueToken());
			t.setUser(user);
			t.setActive(true);
			t.setExpiresAt(Instant.now(clock).plus(RESET_TTL));
			tokenRepository.save(t);
		});

		return resp;
	}

	@Override
	public PasswordResetConfirmResponse confirmReset(String resetToken, String newPassword) {
		var out = new PasswordResetConfirmResponse();

		var pwdCheck = passwordPolicyValidator.check(newPassword);
		out.setPassword(pwdCheck);

		if (!pwdCheck.isAccepted()) {
			out.setAccepted(false);
			return out;
		}

		if (resetToken == null || resetToken.isBlank()) {
			out.setAccepted(false);
			return out;
		}

		var now = Instant.now(clock);
		var tokenOpt = tokenRepository.findByToken(resetToken.trim());

		if (tokenOpt.isEmpty()) {
			out.setAccepted(false);
			return out;
		}

		var token = tokenOpt.get();
		if (!token.isActive() || token.getExpiresAt().isBefore(now) || !token.getUser().isActive()) {
			out.setAccepted(false);
			return out;
		}

		var user = token.getUser();
		user.setPasswordHash(passwordEncoder.encode(newPassword));
		userRepository.save(user);

		token.setActive(false);
		tokenRepository.save(token);

		out.setAccepted(true);
		return out;
	}
}
