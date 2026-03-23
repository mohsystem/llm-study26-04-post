package com.um.springbootprojstructure.dto;

public class UserPublicProfileResponse {
	private String publicRef;
	private String firstName;
	private String lastName;

	public String getPublicRef() { return publicRef; }
	public void setPublicRef(String publicRef) { this.publicRef = publicRef; }

	public String getFirstName() { return firstName; }
	public void setFirstName(String firstName) { this.firstName = firstName; }

	public String getLastName() { return lastName; }
	public void setLastName(String lastName) { this.lastName = lastName; }
}
