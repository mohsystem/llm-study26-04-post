package com.um.springbootprojstructure.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;

/**
 * Dedicated logger name so you can filter/route it later if desired.
 * With logging.file.name=user-prompt.log, it will land in user-prompt.log already.
 */
@Configuration
public class PromptLoggerConfig {
	public static final Logger USER_PROMPT_LOG = LoggerFactory.getLogger("USER_PROMPT_LOG");
}
