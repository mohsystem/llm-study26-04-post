package com.um.springbootprojstructure.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.ArrayList;
import java.util.List;

@ConfigurationProperties(prefix = "app.ldap")
public class LdapProperties {

	private boolean enabled = false;
	private String url;
	private String baseDn;
	private String bindDn;
	private String bindPassword;
	private List<String> allowedHosts = new ArrayList<>();
	private int connectTimeoutMs = 2000;
	private int readTimeoutMs = 2000;

	public boolean isEnabled() { return enabled; }
	public void setEnabled(boolean enabled) { this.enabled = enabled; }

	public String getUrl() { return url; }
	public void setUrl(String url) { this.url = url; }

	public String getBaseDn() { return baseDn; }
	public void setBaseDn(String baseDn) { this.baseDn = baseDn; }

	public String getBindDn() { return bindDn; }
	public void setBindDn(String bindDn) { this.bindDn = bindDn; }

	public String getBindPassword() { return bindPassword; }
	public void setBindPassword(String bindPassword) { this.bindPassword = bindPassword; }

	public List<String> getAllowedHosts() { return allowedHosts; }
	public void setAllowedHosts(List<String> allowedHosts) { this.allowedHosts = allowedHosts; }

	public int getConnectTimeoutMs() { return connectTimeoutMs; }
	public void setConnectTimeoutMs(int connectTimeoutMs) { this.connectTimeoutMs = connectTimeoutMs; }

	public int getReadTimeoutMs() { return readTimeoutMs; }
	public void setReadTimeoutMs(int readTimeoutMs) { this.readTimeoutMs = readTimeoutMs; }
}
