package com.um.springbootprojstructure.controller;

import com.um.springbootprojstructure.dto.UserCreateRequest;
import com.um.springbootprojstructure.dto.UserPublicProfileResponse;
import com.um.springbootprojstructure.dto.UserPublicProfileUpdateRequest;
import com.um.springbootprojstructure.dto.UserResponse;
import com.um.springbootprojstructure.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

	private final UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	@PreAuthorize("hasRole('ADMIN')")
	public UserResponse createUser(@Valid @RequestBody UserCreateRequest req) {
		return userService.createUser(req);
	}

	@GetMapping
	@PreAuthorize("hasRole('ADMIN')")
	public List<UserResponse> getAll() {
		return userService.getAll();
	}

	@GetMapping("/id/{id}")
	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	public UserResponse getById(@PathVariable Long id) {
		return userService.getById(id);
	}

	@GetMapping("/{publicRef}")
	public UserPublicProfileResponse getPublicProfile(@PathVariable String publicRef) {
		return userService.getPublicProfileByRef(publicRef);
	}

	@PutMapping("/{publicRef}")
	@PreAuthorize("hasRole('ADMIN')")
	public UserPublicProfileResponse updatePublicProfile(@PathVariable String publicRef,
														 @Valid @RequestBody UserPublicProfileUpdateRequest req) {
		return userService.updatePublicProfileByRef(publicRef, req);
	}
}
