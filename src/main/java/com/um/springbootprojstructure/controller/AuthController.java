package com.um.springbootprojstructure.controller;

import com.um.springbootprojstructure.config.SessionTokenExtractor;
import com.um.springbootprojstructure.dto.LogoutResponse;
import com.um.springbootprojstructure.dto.RefreshTokenRequest;
import com.um.springbootprojstructure.dto.SessionTokenResponse;
import com.um.springbootprojstructure.service.SessionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	private final SessionService sessionService;
	private final SessionTokenExtractor sessionTokenExtractor;

	public AuthController(SessionService sessionService, SessionTokenExtractor sessionTokenExtractor) {
		this.sessionService = sessionService;
		this.sessionTokenExtractor = sessionTokenExtractor;
	}

	@PostMapping("/refresh")
	public SessionTokenResponse refresh(@Valid @RequestBody RefreshTokenRequest req) {
		return sessionService.refresh(req.getSessionToken());
	}

	@PostMapping("/logout")
	public ResponseEntity<LogoutResponse> logout(
			@RequestHeader(name = "Authorization", required = false) String authorization) {

		String token = sessionTokenExtractor.extractFromAuthorizationHeader(authorization);
		sessionService.logout(token);

		return ResponseEntity.status(HttpStatus.OK)
				.body(new LogoutResponse(true, Instant.now()));
	}
}
