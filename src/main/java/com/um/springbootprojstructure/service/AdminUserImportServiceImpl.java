package com.um.springbootprojstructure.service;

import com.um.springbootprojstructure.dto.AdminXmlImportSummaryResponse;
import com.um.springbootprojstructure.dto.UserCreateRequest;
import com.um.springbootprojstructure.entity.User;
import com.um.springbootprojstructure.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilderFactory;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.time.Instant;
import java.util.Locale;

@Service
@Transactional
public class AdminUserImportServiceImpl implements AdminUserImportService {

	private final DocumentBuilderFactory dbf;
	private final UserService userService;
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;

	private static final int MAX_USERS_PER_IMPORT = 2000;
	private static final int MAX_EMAIL_LEN = 150;
	private static final int MAX_NAME_LEN = 100;

	public AdminUserImportServiceImpl(DocumentBuilderFactory dbf,
									  UserService userService,
									  UserRepository userRepository,
									  PasswordEncoder passwordEncoder) {
		this.dbf = dbf;
		this.userService = userService;
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	public AdminXmlImportSummaryResponse importLegacyUsersFromXml(Path xmlFilePath) {
		if (xmlFilePath == null) throw new IllegalArgumentException("xmlFilePath is required");

		final Path realPath;
		try {
			realPath = xmlFilePath.toRealPath(LinkOption.NOFOLLOW_LINKS);
		} catch (Exception e) {
			throw new IllegalArgumentException("Cannot resolve XML file path securely", e);
		}

		AdminXmlImportSummaryResponse summary = new AdminXmlImportSummaryResponse();

		try (InputStream in = Files.newInputStream(realPath)) {
			Document doc = dbf.newDocumentBuilder().parse(in);
			doc.getDocumentElement().normalize();

			NodeList userNodes = doc.getElementsByTagName("user");
			int total = Math.min(userNodes.getLength(), MAX_USERS_PER_IMPORT);

			for (int i = 0; i < total; i++) {
				Node n = userNodes.item(i);
				if (n.getNodeType() != Node.ELEMENT_NODE) continue;

				Element e = (Element) n;

				String legacyId = text(e, "legacyId");
				String email = text(e, "email");
				String firstName = text(e, "firstName");
				String lastName = text(e, "lastName");
				String activeStr = text(e, "active");

				if (isBlank(email) || email.length() > MAX_EMAIL_LEN) {
					summary.getRejected().add(new AdminXmlImportSummaryResponse.RecordIssue(legacyId, email,
							"Missing/invalid email"));
					continue;
				}
				if (!looksLikeEmail(email)) {
					summary.getRejected().add(new AdminXmlImportSummaryResponse.RecordIssue(legacyId, email,
							"Email format invalid"));
					continue;
				}
				if (!isBlank(firstName) && firstName.length() > MAX_NAME_LEN) {
					summary.getRejected().add(new AdminXmlImportSummaryResponse.RecordIssue(legacyId, email,
							"firstName too long"));
					continue;
				}
				if (!isBlank(lastName) && lastName.length() > MAX_NAME_LEN) {
					summary.getRejected().add(new AdminXmlImportSummaryResponse.RecordIssue(legacyId, email,
							"lastName too long"));
					continue;
				}

				if (userRepository.existsByEmail(email)) {
					summary.getSkipped().add(new AdminXmlImportSummaryResponse.RecordIssue(legacyId, email,
							"Duplicate email; user already exists"));
					continue;
				}

				String randomPassword = "Imported_" + Instant.now().toEpochMilli() + "_" + i + "_ChangeMe!123";

				UserCreateRequest req = new UserCreateRequest();
				req.setEmail(email);
				req.setFirstName(isBlank(firstName) ? "Unknown" : firstName);
				req.setLastName(isBlank(lastName) ? "Unknown" : lastName);
				req.setPassword(randomPassword);

				try {
					var created = userService.createUser(req);

					boolean active = parseBooleanLenient(activeStr, true);
					if (!active) {
						User u = userRepository.findByEmail(email).orElseThrow();
						u.setActive(false);
						userRepository.save(u);
					}

					summary.getImportedPublicRefs().add(created.getPublicRef());
				} catch (Exception ex) {
					summary.getRejected().add(new AdminXmlImportSummaryResponse.RecordIssue(legacyId, email,
							"Create failed: " + safeReason(ex.getMessage())));
				}
			}

			if (userNodes.getLength() > MAX_USERS_PER_IMPORT) {
				summary.getRejected().add(new AdminXmlImportSummaryResponse.RecordIssue(null, null,
						"Import truncated: too many user records (max " + MAX_USERS_PER_IMPORT + ")"));
			}

		} catch (Exception ex) {
			throw new IllegalArgumentException("Failed to parse/import XML", ex);
		}

		summary.setImportedCount(summary.getImportedPublicRefs().size());
		summary.setSkippedCount(summary.getSkipped().size());
		summary.setRejectedCount(summary.getRejected().size());
		return summary;
	}

	private static String text(Element parent, String tag) {
		NodeList nl = parent.getElementsByTagName(tag);
		if (nl.getLength() == 0) return null;
		Node n = nl.item(0);
		return n == null ? null : n.getTextContent();
	}

	private static boolean isBlank(String s) {
		return s == null || s.trim().isEmpty();
	}

	private static boolean looksLikeEmail(String email) {
		String e = email.trim();
		int at = e.indexOf('@');
		return at > 0 && at < e.length() - 3 && e.indexOf('.', at) > at + 1;
	}

	private static boolean parseBooleanLenient(String s, boolean defaultVal) {
		if (s == null) return defaultVal;
		String v = s.trim().toLowerCase(Locale.ROOT);
		if (v.equals("true") || v.equals("1") || v.equals("yes")) return true;
		if (v.equals("false") || v.equals("0") || v.equals("no")) return false;
		return defaultVal;
	}

	private static String safeReason(String msg) {
		if (msg == null) return "unknown";
		return msg.length() > 200 ? msg.substring(0, 200) : msg;
	}
}
