package com.iplus.studentManagement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;


@Entity
public class Student {
	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	private long id;
	
	@NotBlank(message= "FirstName is required")
	private String firstname;
	
	@NotBlank(message= "LastName is required")
	private String lastname;
	
	@Email(message= "Email is required")
	private String email;

	public Student(long id, @NotBlank(message = "FirstName is required") String firstname,
			@NotBlank(message = "LastName is required") String lastname,
			@Email(message = "Email is required") String email) {
		super();
		this.id = id;
		this.firstname = firstname;
		this.lastname = lastname;
		this.email = email;
	}

	public Student() {}
	
	
	
	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getFirstname() {
		return firstname;
	}

	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}

	public String getLastname() {
		return lastname;
	}

	public void setLastname(String lastname) {
		this.lastname = lastname;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	

}
