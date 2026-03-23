package com.um.springbootprojstructure.mapper;

import com.um.springbootprojstructure.dto.UserPublicProfileResponse;
import com.um.springbootprojstructure.dto.UserResponse;
import com.um.springbootprojstructure.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

	public UserResponse toResponse(User u) {
		UserResponse r = new UserResponse();
		r.setId(u.getId());
		r.setPublicRef(u.getPublicRef());
		r.setFirstName(u.getFirstName());
		r.setLastName(u.getLastName());
		r.setEmail(u.getEmail());
		r.setActive(u.isActive());
		r.setRoles(u.getRoles());
		r.setCreatedAt(u.getCreatedAt());
		r.setUpdatedAt(u.getUpdatedAt());
		return r;
	}

	public UserPublicProfileResponse toPublicProfile(User u) {
		UserPublicProfileResponse p = new UserPublicProfileResponse();
		p.setPublicRef(u.getPublicRef());
		p.setFirstName(u.getFirstName());
		p.setLastName(u.getLastName());
		return p;
	}
}
