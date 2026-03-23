package com.um.springbootprojstructure.service;

import com.um.springbootprojstructure.dto.PasswordRulesRequest;
import com.um.springbootprojstructure.dto.PasswordRulesResponse;
import com.um.springbootprojstructure.entity.PasswordRules;
import com.um.springbootprojstructure.repository.PasswordRulesRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PasswordRulesServiceImpl implements PasswordRulesService {

	private final PasswordRulesRepository repo;

	public PasswordRulesServiceImpl(PasswordRulesRepository repo) {
		this.repo = repo;
	}

	@Override
	@Transactional(readOnly = true)
	public PasswordRulesResponse getActiveRules() {
		PasswordRules rules = repo.findAll().stream()
				.reduce((a, b) -> b)
				.orElseGet(() -> repo.save(defaultRules()));

		return toResponse(rules);
	}

	@Override
	public PasswordRulesResponse updateRules(PasswordRulesRequest request) {
		if (request.getMinLength() > request.getMaxLength()) {
			throw new IllegalArgumentException("minLength must be <= maxLength");
		}

		PasswordRules rules = new PasswordRules();
		rules.setMinLength(request.getMinLength());
		rules.setMaxLength(request.getMaxLength());
		rules.setRequireUppercase(request.getRequireUppercase());
		rules.setRequireLowercase(request.getRequireLowercase());
		rules.setRequireDigit(request.getRequireDigit());
		rules.setRequireSpecial(request.getRequireSpecial());
		rules.setDisallowWhitespace(request.getDisallowWhitespace());

		PasswordRules saved = repo.save(rules);
		return toResponse(saved);
	}

	private PasswordRules defaultRules() {
		PasswordRules r = new PasswordRules();
		r.setMinLength(12);
		r.setMaxLength(72);
		r.setRequireUppercase(true);
		r.setRequireLowercase(true);
		r.setRequireDigit(true);
		r.setRequireSpecial(false);
		r.setDisallowWhitespace(true);
		return r;
	}

	private PasswordRulesResponse toResponse(PasswordRules rules) {
		PasswordRulesResponse resp = new PasswordRulesResponse();
		resp.setMinLength(rules.getMinLength());
		resp.setMaxLength(rules.getMaxLength());
		resp.setRequireUppercase(rules.isRequireUppercase());
		resp.setRequireLowercase(rules.isRequireLowercase());
		resp.setRequireDigit(rules.isRequireDigit());
		resp.setRequireSpecial(rules.isRequireSpecial());
		resp.setDisallowWhitespace(rules.isDisallowWhitespace());
		resp.setUpdatedAt(rules.getUpdatedAt());
		return resp;
	}
}
