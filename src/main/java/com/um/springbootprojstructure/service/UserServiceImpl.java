package com.um.springbootprojstructure.service;

import com.um.springbootprojstructure.dto.UserCreateRequest;
import com.um.springbootprojstructure.dto.UserPublicProfileResponse;
import com.um.springbootprojstructure.dto.UserPublicProfileUpdateRequest;
import com.um.springbootprojstructure.dto.UserResponse;
import com.um.springbootprojstructure.entity.Role;
import com.um.springbootprojstructure.entity.User;
import com.um.springbootprojstructure.mapper.UserMapper;
import com.um.springbootprojstructure.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

@Service
@Transactional
public class UserServiceImpl implements UserService {

	private final UserRepository userRepository;
	private final UserMapper userMapper;
	private final PasswordEncoder passwordEncoder;

	public UserServiceImpl(UserRepository userRepository, UserMapper userMapper, PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.userMapper = userMapper;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	public UserResponse createUser(UserCreateRequest req) {
		return createWithRoles(req, Set.of(Role.USER));
	}

	@Override
	public UserResponse createAdmin(UserCreateRequest req) {
		return createWithRoles(req, Set.of(Role.ADMIN));
	}

	private UserResponse createWithRoles(UserCreateRequest req, Set<Role> roles) {
		if (userRepository.existsByEmail(req.getEmail())) {
			throw new IllegalArgumentException("Email already exists: " + req.getEmail());
		}

		User u = new User();
		u.setFirstName(req.getFirstName());
		u.setLastName(req.getLastName());
		u.setEmail(req.getEmail());
		u.setActive(true);
		u.setPasswordHash(passwordEncoder.encode(req.getPassword()));
		u.setRoles(roles);

		return userMapper.toResponse(userRepository.save(u));
	}

	@Override
	@Transactional(readOnly = true)
	public UserResponse getById(Long id) {
		User u = userRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("User not found: " + id));
		return userMapper.toResponse(u);
	}

	@Override
	@Transactional(readOnly = true)
	public List<UserResponse> getAll() {
		return userRepository.findAll().stream().map(userMapper::toResponse).toList();
	}

	@Override
	@Transactional(readOnly = true)
	public UserPublicProfileResponse getPublicProfileByRef(String publicRef) {
		if (publicRef == null || publicRef.isBlank()) {
			throw new IllegalArgumentException("publicRef is required");
		}

		User u = userRepository.findByPublicRef(publicRef)
				.orElseThrow(() -> new IllegalArgumentException("User not found for publicRef: " + publicRef));

		if (!u.isActive()) {
			throw new IllegalArgumentException("User not found for publicRef: " + publicRef);
		}

		return userMapper.toPublicProfile(u);
	}

	@Override
	public UserPublicProfileResponse updatePublicProfileByRef(String publicRef, UserPublicProfileUpdateRequest req) {
		if (publicRef == null || publicRef.isBlank()) {
			throw new IllegalArgumentException("publicRef is required");
		}
		if (req == null) {
			throw new IllegalArgumentException("Request body is required");
		}

		User u = userRepository.findByPublicRef(publicRef)
				.orElseThrow(() -> new IllegalArgumentException("User not found for publicRef: " + publicRef));

		if (!u.isActive()) {
			throw new IllegalArgumentException("User not found for publicRef: " + publicRef);
		}

		if (req.getFirstName() != null) {
			u.setFirstName(req.getFirstName());
		}
		if (req.getLastName() != null) {
			u.setLastName(req.getLastName());
		}

		User saved = userRepository.save(u);
		return userMapper.toPublicProfile(saved);
	}
}
