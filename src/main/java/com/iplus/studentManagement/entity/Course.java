package com.iplus.studentManagement.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Course {
	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	private long id;
	
	@NotBlank(message= "Course name is required")
	private String coursename;
	
	@NotBlank(message= "Description is required")
	private String Description;

	public Course(long id, @NotBlank(message = "Course name is required") String coursename,
			@NotBlank(message = "Description is required") String description) {
		super();
		this.id = id;
		this.coursename = coursename;
		Description = description;
	}

	public Course() {}
	
	

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getCoursename() {
		return coursename;
	}

	public void setCoursename(String coursename) {
		this.coursename = coursename;
	}

	public String getDescription() {
		return Description;
	}

	public void setDescription(String description) {
		Description = description;
	}
	
	
	
	

}
