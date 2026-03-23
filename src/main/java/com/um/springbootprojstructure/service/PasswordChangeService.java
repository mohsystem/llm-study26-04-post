package com.um.springbootprojstructure.service;

import com.um.springbootprojstructure.dto.PasswordChangeResponse;

public interface PasswordChangeService {
	PasswordChangeResponse changePassword(String sessionToken, String newPassword);
}
