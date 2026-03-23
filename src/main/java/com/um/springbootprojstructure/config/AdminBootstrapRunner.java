package com.um.springbootprojstructure.config;

import com.um.springbootprojstructure.dto.UserCreateRequest;
import com.um.springbootprojstructure.repository.UserRepository;
import com.um.springbootprojstructure.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class AdminBootstrapRunner implements ApplicationRunner {

	private static final Logger LOG = LoggerFactory.getLogger(AdminBootstrapRunner.class);

	private final AdminBootstrapProperties props;
	private final UserRepository userRepository;
	private final UserService userService;

	public AdminBootstrapRunner(AdminBootstrapProperties props, UserRepository userRepository, UserService userService) {
		this.props = props;
		this.userRepository = userRepository;
		this.userService = userService;
	}

	@Override
	public void run(ApplicationArguments args) {
		if (!props.isEnabled()) {
			LOG.info("Admin bootstrap disabled (app.bootstrap.admin.enabled=false).");
			return;
		}

		if (props.getEmail() == null || props.getPassword() == null) {
			throw new IllegalStateException("Admin bootstrap enabled but email/password not configured.");
		}

		if (userRepository.existsByEmail(props.getEmail())) {
			LOG.info("Admin bootstrap: admin already exists: {}", props.getEmail());
			return;
		}

		UserCreateRequest req = new UserCreateRequest();
		req.setEmail(props.getEmail());
		req.setPassword(props.getPassword());
		req.setFirstName(props.getFirstName() == null ? "Admin" : props.getFirstName());
		req.setLastName(props.getLastName() == null ? "User" : props.getLastName());

		userService.createAdmin(req);
		LOG.warn("Admin bootstrap: created admin account {}", props.getEmail());
	}
}
