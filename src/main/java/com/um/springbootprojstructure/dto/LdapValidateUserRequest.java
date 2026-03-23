package com.um.springbootprojstructure.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class LdapValidateUserRequest {

	/**
	 * Choose the enterprise identifier you validate against (e.g., uid, employeeNumber).
	 * This example uses uid.
	 */
	@NotBlank
	@Size(max = 64)
	private String uid;

	@Size(max = 150)
	private String email;

	@Size(max = 100)
	private String firstName;

	@Size(max = 100)
	private String lastName;

	public String getUid() { return uid; }
	public void setUid(String uid) { this.uid = uid; }

	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }

	public String getFirstName() { return firstName; }
	public void setFirstName(String firstName) { this.firstName = firstName; }

	public String getLastName() { return lastName; }
	public void setLastName(String lastName) { this.lastName = lastName; }
}
