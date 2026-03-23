package com.um.springbootprojstructure.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingRequestWrapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class UserPromptLoggingFilter extends OncePerRequestFilter {

	private static final Logger PROMPT_LOG = LoggerFactory.getLogger("USER_PROMPT_LOG");
	private static final int MAX_LOG_BODY_BYTES = 8 * 1024;

	@Override
	protected void doFilterInternal(HttpServletRequest request,
									HttpServletResponse response,
									FilterChain filterChain) throws ServletException, IOException {
		ContentCachingRequestWrapper wrapped = new ContentCachingRequestWrapper(request, MAX_LOG_BODY_BYTES);

		try {
			filterChain.doFilter(wrapped, response);
		} finally {
			String method = wrapped.getMethod();
			String uri = wrapped.getRequestURI();
			String query = wrapped.getQueryString();

			Map<String, String> headers = toHeaderMap(wrapped.getHeaderNames(), wrapped);
			Map<String, String[]> params = wrapped.getParameterMap();

			byte[] bodyBytes = wrapped.getContentAsByteArray();
			String body = bodyBytes.length == 0 ? "" : new String(bodyBytes, StandardCharsets.UTF_8);

			PROMPT_LOG.info("Incoming request: method={}, uri={}, query={}, headers={}, params={}, body(truncated,max={}B)={}",
					method, uri, query, headers, params, MAX_LOG_BODY_BYTES, body);
		}
	}

	private Map<String, String> toHeaderMap(Enumeration<String> headerNames, HttpServletRequest request) {
		if (headerNames == null) return Collections.emptyMap();
		return Collections.list(headerNames).stream()
				.collect(Collectors.toMap(h -> h, request::getHeader));
	}
}
