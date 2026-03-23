package com.um.springbootprojstructure.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(LdapProperties.class)
public class LdapConfig {
}
