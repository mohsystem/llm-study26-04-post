package com.um.springbootprojstructure.controller;

import com.um.springbootprojstructure.dto.AdminXmlImportSummaryResponse;
import com.um.springbootprojstructure.service.AdminUserImportService;
import jakarta.validation.constraints.NotNull;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.PosixFilePermissions;

@RestController
@RequestMapping("/api/admin/users")
public class AdminUserImportController {

	private final AdminUserImportService importService;

	public AdminUserImportController(AdminUserImportService importService) {
		this.importService = importService;
	}

	@PostMapping(path = "/import-xml", consumes = "multipart/form-data")
	@PreAuthorize("hasRole('ADMIN')")
	public AdminXmlImportSummaryResponse importXml(@RequestPart("file") @NotNull MultipartFile file) throws Exception {
		if (file.isEmpty()) {
			throw new IllegalArgumentException("Uploaded file is empty");
		}

		String original = file.getOriginalFilename();
		if (original != null && StringUtils.hasText(original) && !original.toLowerCase().endsWith(".xml")) {
			throw new IllegalArgumentException("Only .xml files are accepted");
		}

		Path tmp = Files.createTempFile("legacy-users-", ".xml");

		try {
			Files.setPosixFilePermissions(tmp, PosixFilePermissions.fromString("rw-------"));
		} catch (UnsupportedOperationException ignored) {
		}

		try {
			try (InputStream in = file.getInputStream()) {
				Files.copy(in, tmp, StandardCopyOption.REPLACE_EXISTING);
			}

			return importService.importLegacyUsersFromXml(tmp);

		} finally {
			try {
				Files.deleteIfExists(tmp);
			} catch (Exception ignored) {
			}
		}
	}
}
