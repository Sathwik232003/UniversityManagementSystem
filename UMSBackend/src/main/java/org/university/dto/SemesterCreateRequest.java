package org.university.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class SemesterCreateRequest {
	
	@NotNull(message="semesterNumber is required")
	private Integer semesterNumber;
	
	@NotNull(message="Acadamic year is required")
	private Integer academicYear;
	
	
	@NotNull(message="start date is required")
	private LocalDate startDate;
	
	@NotNull(message="end date is required")
	private LocalDate endDate;
	
	@NotBlank(message="status is required")
	private String status;

	public Integer getSemesterNumber() {
		return semesterNumber;
	}

	public void setSemesterNumber(Integer semesterNumber) {
		this.semesterNumber = semesterNumber;
	}

	public Integer getAcademicYear() {
		return academicYear;
	}

	public void setAcademicYear(Integer academicYear) {
		this.academicYear = academicYear;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	
	

}
