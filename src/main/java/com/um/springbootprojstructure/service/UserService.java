package com.um.springbootprojstructure.service;

import com.um.springbootprojstructure.dto.UserCreateRequest;
import com.um.springbootprojstructure.dto.UserPublicProfileResponse;
import com.um.springbootprojstructure.dto.UserPublicProfileUpdateRequest;
import com.um.springbootprojstructure.dto.UserResponse;

import java.util.List;

public interface UserService {
	UserResponse createUser(UserCreateRequest req);
	UserResponse createAdmin(UserCreateRequest req);
	UserResponse getById(Long id);
	List<UserResponse> getAll();
	UserPublicProfileResponse getPublicProfileByRef(String publicRef);
	UserPublicProfileResponse updatePublicProfileByRef(String publicRef, UserPublicProfileUpdateRequest req);
}
