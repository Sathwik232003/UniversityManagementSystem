package org.university.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CourseCreateRequest {
	
	@NotBlank(message="Course code is present")
	private String courseCode;
	
	@NotBlank(message="Course name is required")
	private String coureseName;
	
	@NotNull(message="credits are required")
	private Integer credits;
	
	@NotNull(message="Semester Id is required")
	private Long semseterId;
	
	@NotNull(message="Department Id is required")
	private Long departmentId;
	
	@NotNull(message="Faculty Is is required")
	private Long facultyId;
	
	@NotNull(message="Course type is required")
	private String courseType;

	public String getCourseCode() {
		return courseCode;
	}

	public void setCourseCode(String courseCode) {
		this.courseCode = courseCode;
	}

	public String getCoureseName() {
		return coureseName;
	}

	public void setCoureseName(String coureseName) {
		this.coureseName = coureseName;
	}

	public Integer getCredits() {
		return credits;
	}

	public void setCredits(Integer credits) {
		this.credits = credits;
	}

	public Long getSemseterId() {
		return semseterId;
	}

	public void setSemseterId(Long semseterId) {
		this.semseterId = semseterId;
	}

	public Long getFacultyId() {
		return facultyId;
	}

	public void setFacultyId(Long facultyId) {
		this.facultyId = facultyId;
	}

	public Long getDepartmentId() {
		return departmentId;
	}

	public void setDepartmentId(Long departmentId) {
		this.departmentId = departmentId;
	}

	public String getCourseType() {
		return courseType;
	}

	public void setCourseType(String courseType) {
		this.courseType = courseType;
	}
	
	
	
	

}
