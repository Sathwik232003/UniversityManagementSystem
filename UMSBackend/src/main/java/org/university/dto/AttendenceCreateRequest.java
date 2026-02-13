package org.university.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;

public class AttendenceCreateRequest {
	
	@NotNull
	private LocalDate attendenceDate;
	
	@NotNull
	private Long studentId;
	
	
	@NotNull
	private Long facultyId;
	
	@NotNull
	private Long courseId;
	
	@NotNull
	private String status;

	public LocalDate getAttendenceDate() {
		return attendenceDate;
	}

	public void setAttendenceDate(LocalDate attendenceDate) {
		this.attendenceDate = attendenceDate;
	}

	public Long getStudentId() {
		return studentId;
	}

	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}

	public Long getFacultyId() {
		return facultyId;
	}

	public void setFacultyId(Long facultyId) {
		this.facultyId = facultyId;
	}

	public Long getCourseId() {
		return courseId;
	}

	public void setCourseId(Long courseId) {
		this.courseId = courseId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	

}
