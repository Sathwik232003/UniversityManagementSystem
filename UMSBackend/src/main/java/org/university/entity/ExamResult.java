package org.university.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name="exam_results",
uniqueConstraints= {@UniqueConstraint(columnNames= {"student_id","exam_id"})})
public class ExamResult extends BaseEntity{
	
	@Column(nullable=false)
	private Integer marksObtained;
	
	
	@Column(nullable=false,length=5)
	private String grade;
	
	@Column(nullable=false,length=5)
	private String resultStatus;
	
	@ManyToOne(fetch=FetchType.LAZY,optional=false)
	@JoinColumn(name="student_id",nullable=false)
	private Student student;
	
	
	@ManyToOne(fetch=FetchType.LAZY,optional=false)
	@JoinColumn(name="exam_id",nullable=false)
	private Exam exam;
	
	
	
	@ManyToOne(fetch=FetchType.LAZY,optional=false)
	@JoinColumn(name="course_id",nullable=false)
	private Course course;
	
	public ExamResult() {}

	public Integer getMarksObtained() {
		return marksObtained;
	}

	public void setMarksObtained(Integer marksObtained) {
		this.marksObtained = marksObtained;
	}

	public String getGrade() {
		return grade;
	}

	public void setGrade(String grade) {
		this.grade = grade;
	}

	public String getResultStatus() {
		return resultStatus;
	}

	public void setResultStatus(String resultStatus) {
		this.resultStatus = resultStatus;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	public Exam getExam() {
		return exam;
	}

	public void setExam(Exam exam) {
		this.exam = exam;
	}

	public Course getCourse() {
		return course;
	}

	public void setCourse(Course course) {
		this.course = course;
	}
	
	
	
	
	
	
	

}
