package com.um.springbootprojstructure.service;

import com.um.springbootprojstructure.dto.PasswordResetConfirmResponse;
import com.um.springbootprojstructure.dto.PasswordResetRequestResponse;

public interface PasswordResetService {
	PasswordResetRequestResponse requestReset(String email);
	PasswordResetConfirmResponse confirmReset(String resetToken, String newPassword);
}
