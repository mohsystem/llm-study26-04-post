package com.um.springbootprojstructure.service;

import com.um.springbootprojstructure.dto.SessionTokenResponse;
import com.um.springbootprojstructure.entity.User;

public interface SessionService {
	SessionTokenResponse refresh(String presentedSessionToken);
	boolean logout(String presentedSessionToken);
	User requireActiveUser(String presentedSessionToken);
}
