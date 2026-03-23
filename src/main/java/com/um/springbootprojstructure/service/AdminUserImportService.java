package com.um.springbootprojstructure.service;

import com.um.springbootprojstructure.dto.AdminXmlImportSummaryResponse;

import java.nio.file.Path;

public interface AdminUserImportService {
	AdminXmlImportSummaryResponse importLegacyUsersFromXml(Path xmlFilePath);
}
