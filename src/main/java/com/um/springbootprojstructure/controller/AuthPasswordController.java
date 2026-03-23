package com.um.springbootprojstructure.controller;

import com.um.springbootprojstructure.config.SessionTokenExtractor;
import com.um.springbootprojstructure.dto.PasswordChangeRequest;
import com.um.springbootprojstructure.dto.PasswordChangeResponse;
import com.um.springbootprojstructure.service.PasswordChangeService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth/password")
public class AuthPasswordController {

	private final PasswordChangeService passwordChangeService;
	private final SessionTokenExtractor sessionTokenExtractor;

	public AuthPasswordController(PasswordChangeService passwordChangeService,
								  SessionTokenExtractor sessionTokenExtractor) {
		this.passwordChangeService = passwordChangeService;
		this.sessionTokenExtractor = sessionTokenExtractor;
	}

	@PostMapping("/change")
	public PasswordChangeResponse change(@RequestHeader(name = "Authorization", required = false) String authorization,
										 @Valid @RequestBody PasswordChangeRequest req) {
		String token = sessionTokenExtractor.extractFromAuthorizationHeader(authorization);
		return passwordChangeService.changePassword(token, req.getNewPassword());
	}
}
