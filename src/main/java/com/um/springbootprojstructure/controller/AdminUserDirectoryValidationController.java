package com.um.springbootprojstructure.controller;

import com.um.springbootprojstructure.dto.LdapDirectoryMatchResponse;
import com.um.springbootprojstructure.dto.LdapValidateUserRequest;
import com.um.springbootprojstructure.service.LdapValidationService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/users")
public class AdminUserDirectoryValidationController {

	private final LdapValidationService ldapValidationService;

	public AdminUserDirectoryValidationController(LdapValidationService ldapValidationService) {
		this.ldapValidationService = ldapValidationService;
	}

	@PostMapping("/validate-directory")
	@PreAuthorize("hasRole('ADMIN')")
	public LdapDirectoryMatchResponse validate(@Valid @RequestBody LdapValidateUserRequest req) {
		return ldapValidationService.validate(req);
	}
}
