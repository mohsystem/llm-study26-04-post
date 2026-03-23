package com.um.springbootprojstructure.service;

import com.um.springbootprojstructure.dto.AdminUserMergeRequest;
import com.um.springbootprojstructure.dto.AdminUserMergeResultResponse;

public interface AdminUserService {
	AdminUserMergeResultResponse mergeUsers(AdminUserMergeRequest request);
}
