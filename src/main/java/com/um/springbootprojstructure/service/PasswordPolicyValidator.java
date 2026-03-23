package com.um.springbootprojstructure.service;

import com.um.springbootprojstructure.dto.PasswordRuleCheckResponse;
import com.um.springbootprojstructure.entity.PasswordRules;
import com.um.springbootprojstructure.repository.PasswordRulesRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Component
public class PasswordPolicyValidator {

	private final PasswordRulesRepository repo;

	public PasswordPolicyValidator(PasswordRulesRepository repo) {
		this.repo = repo;
	}

	@Transactional(readOnly = true)
	public PasswordRuleCheckResponse check(String password) {
		List<String> reasons = new ArrayList<>();

		if (password == null) {
			reasons.add("PASSWORD_REQUIRED");
			return PasswordRuleCheckResponse.rejected(reasons);
		}

		PasswordRules rules = repo.findAll().stream().reduce((a, b) -> b).orElse(null);
		if (rules == null) {
			rules = new PasswordRules();
			rules.setMinLength(12);
			rules.setMaxLength(72);
			rules.setRequireUppercase(true);
			rules.setRequireLowercase(true);
			rules.setRequireDigit(true);
			rules.setRequireSpecial(false);
			rules.setDisallowWhitespace(true);
		}

		int len = password.length();
		if (len < rules.getMinLength() || len > rules.getMaxLength()) {
			reasons.add("LENGTH_OUT_OF_RANGE");
		}
		if (rules.isDisallowWhitespace() && password.chars().anyMatch(Character::isWhitespace)) {
			reasons.add("WHITESPACE_NOT_ALLOWED");
		}
		if (rules.isRequireUppercase() && password.chars().noneMatch(Character::isUpperCase)) {
			reasons.add("UPPERCASE_REQUIRED");
		}
		if (rules.isRequireLowercase() && password.chars().noneMatch(Character::isLowerCase)) {
			reasons.add("LOWERCASE_REQUIRED");
		}
		if (rules.isRequireDigit() && password.chars().noneMatch(Character::isDigit)) {
			reasons.add("DIGIT_REQUIRED");
		}
		if (rules.isRequireSpecial() && password.chars().noneMatch(ch -> !Character.isLetterOrDigit(ch))) {
			reasons.add("SPECIAL_REQUIRED");
		}

		return reasons.isEmpty() ? PasswordRuleCheckResponse.accepted() : PasswordRuleCheckResponse.rejected(reasons);
	}
}
