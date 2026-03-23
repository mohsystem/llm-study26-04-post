package com.um.springbootprojstructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
			.csrf(csrf -> csrf.disable())
			.authorizeHttpRequests(auth -> auth
				.requestMatchers("/h2-console/**").permitAll()
				.requestMatchers(HttpMethod.POST, "/api/auth/refresh").permitAll()
				.requestMatchers(HttpMethod.POST, "/api/auth/logout").permitAll()
				.requestMatchers(HttpMethod.POST, "/api/auth/register").permitAll()
				.requestMatchers(HttpMethod.POST, "/api/auth/password/change").permitAll()
				.requestMatchers(HttpMethod.POST, "/api/auth/password/reset/request").permitAll()
				.requestMatchers(HttpMethod.POST, "/api/auth/password/reset/confirm").permitAll()
				.requestMatchers("/api/admin/**").hasRole("ADMIN")
				.requestMatchers(HttpMethod.GET, "/api/users/*").permitAll()
				.requestMatchers(HttpMethod.PUT, "/api/users/*").hasRole("ADMIN")
				.requestMatchers(HttpMethod.POST, "/api/users").hasRole("ADMIN")
				.requestMatchers(HttpMethod.GET, "/api/users").hasRole("ADMIN")
				.requestMatchers(HttpMethod.GET, "/api/users/id/**").hasAnyRole("ADMIN", "USER")
				.anyRequest().authenticated()
			)
			.httpBasic(Customizer.withDefaults());

		http.headers(headers -> headers.frameOptions(frame -> frame.disable()));
		return http.build();
	}
}
