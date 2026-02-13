package org.university.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.validation.constraints.NotNull;

public class ExamCreateRequest {
	@NotNull
	LocalDate examDate;
	
	@NotNull
	private String examType;
	
	@NotNull
	private Integer maxMarks;
	
	@NotNull
	private Long course_id;
	
	@NotNull
	private Long semester_id;
	

//	public ExamCreateRequest() {
//		super();
//	}
//
//	public ExamCreateRequest(@NotNull LocalDateTime examDate, @NotNull String examType, @NotNull Integer maxMarks,
//			@NotNull Long course_id, @NotNull Long semester_id) {
//		super();
//		ExamDate = examDate;
//		ExamType = examType;
//		MaxMarks = maxMarks;
//		this.course_id = course_id;
//		this.semester_id = semester_id;
//	}

	public LocalDate getExamDate() {
		return examDate;
	}

	public void setExamDate(LocalDate examDate) {
		this.examDate = examDate;
	}

	public String getExamType() {
		return examType;
	}

	public void setExamType(String examType) {
		this.examType = examType;
	}

	public Integer getMaxMarks() {
		return maxMarks;
	}

	public void setMaxMarks(Integer maxMarks) {
		this.maxMarks = maxMarks;
	}

	public Long getCourse_id() {
		return course_id;
	}

	public void setCourse_id(Long course_id) {
		this.course_id = course_id;
	}

	public Long getSemester_id() {
		return semester_id;
	}

	public void setSemester_id(Long semester_id) {
		this.semester_id = semester_id;
	}

	
	
	

}
