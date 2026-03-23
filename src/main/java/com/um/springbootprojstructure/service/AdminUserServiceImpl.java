package com.um.springbootprojstructure.service;

import com.um.springbootprojstructure.dto.AdminUserMergeRequest;
import com.um.springbootprojstructure.dto.AdminUserMergeResultResponse;
import com.um.springbootprojstructure.entity.SessionToken;
import com.um.springbootprojstructure.entity.User;
import com.um.springbootprojstructure.repository.SessionTokenRepository;
import com.um.springbootprojstructure.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class AdminUserServiceImpl implements AdminUserService {

	private final UserRepository userRepository;
	private final SessionTokenRepository sessionTokenRepository;

	public AdminUserServiceImpl(UserRepository userRepository, SessionTokenRepository sessionTokenRepository) {
		this.userRepository = userRepository;
		this.sessionTokenRepository = sessionTokenRepository;
	}

	@Override
	public AdminUserMergeResultResponse mergeUsers(AdminUserMergeRequest request) {
		if (request == null) throw new IllegalArgumentException("Request is required");

		String sourceRef = safe(request.getSourcePublicRef());
		String targetRef = safe(request.getTargetPublicRef());
		if (sourceRef.equals(targetRef)) {
			throw new IllegalArgumentException("sourcePublicRef and targetPublicRef must be different");
		}

		User source = userRepository.findByPublicRef(sourceRef)
				.orElseThrow(() -> new IllegalArgumentException("Source user not found"));
		User target = userRepository.findByPublicRef(targetRef)
				.orElseThrow(() -> new IllegalArgumentException("Target user not found"));

		if (!source.isActive()) {
			throw new IllegalArgumentException("Source user is inactive; cannot merge");
		}

		List<String> changes = new ArrayList<>();
		boolean targetUpdated = false;

		if (isBlank(target.getFirstName()) && !isBlank(source.getFirstName())) {
			target.setFirstName(source.getFirstName());
			changes.add("target.firstName filled from source");
			targetUpdated = true;
		}
		if (isBlank(target.getLastName()) && !isBlank(source.getLastName())) {
			target.setLastName(source.getLastName());
			changes.add("target.lastName filled from source");
			targetUpdated = true;
		}

		int rolesBefore = target.getRoles().size();
		target.getRoles().addAll(source.getRoles());
		if (target.getRoles().size() != rolesBefore) {
			changes.add("target.roles unioned with source.roles");
			targetUpdated = true;
		}

		boolean activateTarget = Boolean.TRUE.equals(request.getActivateTargetIfSourceActive());
		if (activateTarget && !target.isActive() && source.isActive()) {
			target.setActive(true);
			changes.add("target activated because source was active");
			targetUpdated = true;
		}

		List<SessionToken> tokens = sessionTokenRepository.findByUserId(source.getId());

		int moved = 0;
		for (SessionToken t : tokens) {
			if (t.isActive()) {
				t.setUser(target);
				moved++;
			} else {
				t.setUser(target);
				moved++;
			}
		}
		if (moved > 0) {
			sessionTokenRepository.saveAll(tokens);
			changes.add("moved " + moved + " session token(s) from source to target");
			targetUpdated = true;
		}

		source.setActive(false);
		changes.add("source deactivated");

		if (targetUpdated) userRepository.save(target);
		userRepository.save(source);

		AdminUserMergeResultResponse resp = new AdminUserMergeResultResponse();
		resp.setSourcePublicRef(sourceRef);
		resp.setTargetPublicRef(targetRef);
		resp.setSourceDeactivated(true);
		resp.setTargetUpdated(targetUpdated);
		resp.setChanges(changes);
		resp.setMergedAt(Instant.now());
		return resp;
	}

	private static String safe(String s) {
		if (s == null) throw new IllegalArgumentException("publicRef is required");
		String trimmed = s.trim();
		if (trimmed.isEmpty()) throw new IllegalArgumentException("publicRef is required");
		return trimmed;
	}

	private static boolean isBlank(String s) {
		return s == null || s.trim().isEmpty();
	}
}
