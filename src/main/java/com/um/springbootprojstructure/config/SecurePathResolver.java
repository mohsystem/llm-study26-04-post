package com.um.springbootprojstructure.config;

import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.LinkOption;
import java.nio.file.Path;

@Component
public class SecurePathResolver {

	public Path resolveInsideRoot(Path rootDir, String userSuppliedRelative) throws IOException {
		if (userSuppliedRelative == null || userSuppliedRelative.isBlank()) {
			throw new IllegalArgumentException("Path is required");
		}

		Path candidate = rootDir.resolve(userSuppliedRelative).normalize();
		Path realRoot = rootDir.toRealPath(LinkOption.NOFOLLOW_LINKS);
		Path realCandidate = candidate.toRealPath(LinkOption.NOFOLLOW_LINKS);

		if (!realCandidate.startsWith(realRoot)) {
			throw new SecurityException("Resolved path escapes root");
		}

		return realCandidate;
	}

	public Path realRoot(Path rootDir) throws IOException {
		return rootDir.toRealPath(LinkOption.NOFOLLOW_LINKS);
	}
}
