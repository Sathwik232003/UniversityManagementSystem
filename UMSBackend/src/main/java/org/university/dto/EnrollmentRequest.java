package org.university.dto;

import jakarta.validation.constraints.NotNull;

public class EnrollmentRequest {

	@NotNull
	private Long studentId;
	
	@NotNull
	private Long courseId;
	
	@NotNull
	private Long semseterId;

	//getters and setters
	public Long getStudentId() {
		return studentId;
	}

	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}

	public Long getCourseId() {
		return courseId;
	}

	public void setCourseId(Long courseId) {
		this.courseId = courseId;
	}

	public Long getSemseterId() {
		return semseterId;
	}

	public void setSemseterId(Long semseterId) {
		this.semseterId = semseterId;
	}
	
	
}
