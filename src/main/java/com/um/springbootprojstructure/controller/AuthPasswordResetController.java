package com.um.springbootprojstructure.controller;

import com.um.springbootprojstructure.dto.PasswordResetConfirmRequest;
import com.um.springbootprojstructure.dto.PasswordResetConfirmResponse;
import com.um.springbootprojstructure.dto.PasswordResetRequest;
import com.um.springbootprojstructure.dto.PasswordResetRequestResponse;
import com.um.springbootprojstructure.service.PasswordResetService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth/password/reset")
public class AuthPasswordResetController {

	private final PasswordResetService passwordResetService;

	public AuthPasswordResetController(PasswordResetService passwordResetService) {
		this.passwordResetService = passwordResetService;
	}

	@PostMapping("/request")
	public PasswordResetRequestResponse request(@Valid @RequestBody PasswordResetRequest req) {
		return passwordResetService.requestReset(req.getEmail());
	}

	@PostMapping("/confirm")
	public PasswordResetConfirmResponse confirm(@Valid @RequestBody PasswordResetConfirmRequest req) {
		return passwordResetService.confirmReset(req.getResetToken(), req.getNewPassword());
	}
}
