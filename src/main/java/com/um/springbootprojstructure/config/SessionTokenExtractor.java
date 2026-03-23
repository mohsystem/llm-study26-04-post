package com.um.springbootprojstructure.config;

import org.springframework.stereotype.Component;

@Component
public class SessionTokenExtractor {

	private static final int MIN = 20;
	private static final int MAX = 200;

	public String extractFromAuthorizationHeader(String authorizationHeader) {
		if (authorizationHeader == null) {
			throw new IllegalArgumentException("Missing Authorization header");
		}

		String prefix = "Session ";
		if (!authorizationHeader.startsWith(prefix)) {
			throw new IllegalArgumentException("Unsupported Authorization scheme");
		}

		String token = authorizationHeader.substring(prefix.length()).trim();
		if (token.length() < MIN || token.length() > MAX) {
			throw new IllegalArgumentException("Invalid session token");
		}

		for (int i = 0; i < token.length(); i++) {
			char c = token.charAt(i);
			boolean ok = (c >= 'a' && c <= 'z')
					|| (c >= 'A' && c <= 'Z')
					|| (c >= '0' && c <= '9')
					|| c == '-' || c == '_';
			if (!ok) {
				throw new IllegalArgumentException("Invalid session token");
			}
		}
		return token;
	}
}
