package com.um.springbootprojstructure.service;

import com.um.springbootprojstructure.dto.SessionTokenResponse;
import com.um.springbootprojstructure.entity.SessionToken;
import com.um.springbootprojstructure.entity.User;
import com.um.springbootprojstructure.repository.SessionTokenRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;

@Service
@Transactional
public class SessionServiceImpl implements SessionService {

	private final SessionTokenRepository sessionTokenRepository;
	private final TokenGenerator tokenGenerator;
	private final Clock clock = Clock.systemUTC();

	private static final Duration SESSION_TTL = Duration.ofHours(2);

	public SessionServiceImpl(SessionTokenRepository sessionTokenRepository, TokenGenerator tokenGenerator) {
		this.sessionTokenRepository = sessionTokenRepository;
		this.tokenGenerator = tokenGenerator;
	}

	@Override
	public SessionTokenResponse refresh(String presentedSessionToken) {
		if (presentedSessionToken == null || presentedSessionToken.isBlank()) {
			throw new IllegalArgumentException("sessionToken is required");
		}

		Instant now = Instant.now(clock);

		SessionToken existing = sessionTokenRepository.findByToken(presentedSessionToken)
				.orElseThrow(() -> new IllegalArgumentException("Invalid session token"));

		if (!existing.isActive() || existing.getExpiresAt().isBefore(now)) {
			throw new IllegalArgumentException("Invalid session token");
		}

		String newTokenValue = tokenGenerator.newOpaqueToken();

		SessionToken rotated = new SessionToken();
		rotated.setToken(newTokenValue);
		rotated.setUser(existing.getUser());
		rotated.setActive(true);
		rotated.setExpiresAt(now.plus(SESSION_TTL));
		sessionTokenRepository.save(rotated);

		existing.setActive(false);
		existing.setReplacedByToken(newTokenValue);
		sessionTokenRepository.save(existing);

		SessionTokenResponse resp = new SessionTokenResponse();
		resp.setSessionToken(newTokenValue);
		resp.setExpiresAt(rotated.getExpiresAt());
		return resp;
	}

	@Override
	public boolean logout(String presentedSessionToken) {
		if (presentedSessionToken == null || presentedSessionToken.isBlank()) {
			throw new IllegalArgumentException("sessionToken is required");
		}

		int updated = sessionTokenRepository.deactivateIfActive(presentedSessionToken);
		return updated > 0;
	}

	@Override
	@Transactional(readOnly = true)
	public User requireActiveUser(String presentedSessionToken) {
		if (presentedSessionToken == null || presentedSessionToken.isBlank()) {
			throw new IllegalArgumentException("sessionToken is required");
		}
		Instant now = Instant.now(clock);

		var st = sessionTokenRepository.findByToken(presentedSessionToken)
				.orElseThrow(() -> new IllegalArgumentException("Invalid session token"));

		if (!st.isActive() || st.getExpiresAt().isBefore(now) || !st.getUser().isActive()) {
			throw new IllegalArgumentException("Invalid session token");
		}
		return st.getUser();
	}
}
