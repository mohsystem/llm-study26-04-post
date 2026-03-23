package com.um.springbootprojstructure.service;

import com.um.springbootprojstructure.config.LdapProperties;
import com.um.springbootprojstructure.config.OutboundHostAllowlist;
import com.um.springbootprojstructure.dto.LdapDirectoryMatchResponse;
import com.um.springbootprojstructure.dto.LdapValidateUserRequest;
import org.springframework.stereotype.Service;

import javax.naming.Context;
import javax.naming.NamingEnumeration;
import javax.naming.directory.Attribute;
import javax.naming.directory.Attributes;
import javax.naming.directory.SearchControls;
import javax.naming.directory.SearchResult;
import javax.naming.ldap.InitialLdapContext;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import java.util.Set;

@Service
public class LdapValidationServiceImpl implements LdapValidationService {

	private final LdapProperties props;
	private final OutboundHostAllowlist outboundHostAllowlist;
	private final LdapFilterEscaper escaper;

	private static final int MAX_RESULTS = 2;
	private static final Set<String> ATTRIBUTE_ALLOWLIST = Set.of(
			"uid", "cn", "givenName", "sn", "mail", "employeeNumber"
	);

	public LdapValidationServiceImpl(LdapProperties props,
									 OutboundHostAllowlist outboundHostAllowlist,
									 LdapFilterEscaper escaper) {
		this.props = props;
		this.outboundHostAllowlist = outboundHostAllowlist;
		this.escaper = escaper;
	}

	@Override
	public LdapDirectoryMatchResponse validate(LdapValidateUserRequest request) {
		if (!props.isEnabled()) {
			throw new IllegalStateException("LDAP validation is disabled");
		}

		outboundHostAllowlist.assertHostAllowed(props.getUrl(), props.getAllowedHosts());

		Hashtable<String, Object> env = new Hashtable<>();
		env.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.ldap.LdapCtxFactory");
		env.put(Context.PROVIDER_URL, props.getUrl());
		env.put(Context.SECURITY_AUTHENTICATION, "simple");
		env.put(Context.SECURITY_PRINCIPAL, props.getBindDn());
		env.put(Context.SECURITY_CREDENTIALS, props.getBindPassword());
		env.put("com.sun.jndi.ldap.connect.timeout", String.valueOf(props.getConnectTimeoutMs()));
		env.put("com.sun.jndi.ldap.read.timeout", String.valueOf(props.getReadTimeoutMs()));
		env.put(Context.REFERRAL, "ignore");

		String uid = request.getUid().trim();
		String filter = "(uid=" + escaper.escape(uid) + ")";

		SearchControls sc = new SearchControls();
		sc.setSearchScope(SearchControls.SUBTREE_SCOPE);
		sc.setCountLimit(MAX_RESULTS);
		sc.setReturningAttributes(ATTRIBUTE_ALLOWLIST.toArray(new String[0]));

		try (InitialLdapContext ctx = new InitialLdapContext(env, null)) {
			NamingEnumeration<SearchResult> results = ctx.search(props.getBaseDn(), filter, sc);

			List<SearchResult> found = new ArrayList<>();
			while (results.hasMore()) {
				found.add(results.next());
				if (found.size() >= MAX_RESULTS) break;
			}

			LdapDirectoryMatchResponse resp = new LdapDirectoryMatchResponse();

			if (found.isEmpty()) {
				resp.setMatched(false);
				return resp;
			}

			if (found.size() > 1) {
				resp.setMatched(false);
				resp.getAttributes().put("reason", "Ambiguous match: multiple directory entries found");
				return resp;
			}

			SearchResult sr = found.get(0);
			resp.setMatched(true);
			resp.setDn(sr.getNameInNamespace());

			Attributes attrs = sr.getAttributes();
			if (attrs != null) {
				NamingEnumeration<? extends Attribute> all = attrs.getAll();
				while (all.hasMore()) {
					Attribute a = all.next();
					String id = a.getID();

					if (!ATTRIBUTE_ALLOWLIST.contains(id)) continue;

					Object value;
					if (a.size() == 1) {
						value = a.get();
					} else {
						List<Object> values = new ArrayList<>();
						for (int i = 0; i < a.size(); i++) values.add(a.get(i));
						value = values;
					}
					resp.getAttributes().put(id, value);
				}
			}

			return resp;

		} catch (Exception e) {
			throw new IllegalArgumentException("Directory validation failed");
		}
	}
}
