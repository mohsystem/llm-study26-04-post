package com.um.springbootprojstructure.repository;

import com.um.springbootprojstructure.entity.SessionToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface SessionTokenRepository extends JpaRepository<SessionToken, Long> {
	Optional<SessionToken> findByToken(String token);
	long deleteByExpiresAtBefore(Instant now);
	List<SessionToken> findByUserId(Long userId);

	@Modifying
	@Query("update SessionToken st set st.active = false where st.token = :token and st.active = true")
	int deactivateIfActive(@Param("token") String token);
}
