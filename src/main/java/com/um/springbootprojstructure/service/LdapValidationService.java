package com.um.springbootprojstructure.service;

import com.um.springbootprojstructure.dto.LdapDirectoryMatchResponse;
import com.um.springbootprojstructure.dto.LdapValidateUserRequest;

public interface LdapValidationService {
	LdapDirectoryMatchResponse validate(LdapValidateUserRequest request);
}
