package com.um.springbootprojstructure.service;

import org.springframework.stereotype.Component;

@Component
public class LdapFilterEscaper {

	/**
	 * RFC 4515 escaping for LDAP search filters.
	 * Prevents injection via characters: * ( ) \ NUL
	 */
	public String escape(String value) {
		if (value == null) return "";
		StringBuilder sb = new StringBuilder(value.length());
		for (int i = 0; i < value.length(); i++) {
			char c = value.charAt(i);
			switch (c) {
				case '*': sb.append("\\2a"); break;
				case '(': sb.append("\\28"); break;
				case ')': sb.append("\\29"); break;
				case '\\': sb.append("\\5c"); break;
				case '\0': sb.append("\\00"); break;
				default: sb.append(c);
			}
		}
		return sb.toString();
	}
}
