package com.um.springbootprojstructure.config;

import org.springframework.stereotype.Component;

import java.net.URI;

@Component
public class OutboundHostAllowlist {

	public void assertHostAllowed(String url, Iterable<String> allowedHosts) {
		if (url == null || url.isBlank()) {
			throw new IllegalArgumentException("LDAP url is not configured");
		}
		URI uri = URI.create(url);
		String host = uri.getHost();
		if (host == null || host.isBlank()) {
			throw new IllegalArgumentException("LDAP url missing host");
		}

		for (String allowed : allowedHosts) {
			if (allowed != null && allowed.equalsIgnoreCase(host)) {
				return;
			}
		}
		throw new SecurityException("Outbound LDAP host is not allowlisted: " + host);
	}
}
