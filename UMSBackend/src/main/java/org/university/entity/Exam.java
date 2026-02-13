package org.university.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="exams")
public class Exam extends BaseEntity{
	
	@Column(nullable=false,length=30)
	private String examType;
	
	@Column(nullable=false)
	private LocalDate examDate;
	
	@Column(nullable=false)
	private Integer maxMarks;
	
	@ManyToOne(fetch=FetchType.LAZY,optional=false)
	@JoinColumn(name="course_id",nullable=false)
	private Course course;
	
	
	@ManyToOne(fetch=FetchType.LAZY,optional=false)
	@JoinColumn(name="semester_id",nullable=false)
	private Semester semester;
	
	public Exam() {}

	public String getExamType() {
		return this.examType;
	}

	public void setExamType(String examType) {
		this.examType = examType;
	}

	public LocalDate getExamDate() {
		return this.examDate;
	}

	public void setExamDate(LocalDate date) {
		this.examDate = date;
	}

	public Integer getMaxMarks() {
		return this.maxMarks;
	}

	public void setMaxMarks(Integer maxMarks) {
		this.maxMarks = maxMarks;
	}

	public Course getCourse() {
		return this.course;
	}

	public void setCourse(Course course) {
		this.course = course;
	}

	public Semester getSemester() {
		return this.semester;
	}

	public void setSemester(Semester semester) {
		this.semester = semester;
	}

	@Override
	public String toString() {
		return "Exam [examType=" + examType + ", examDate=" + examDate + ", maxMarks=" + maxMarks + ", course=" + course
				+ ", semester=" + semester + "]";
	}
	
	
	
	
	

}
