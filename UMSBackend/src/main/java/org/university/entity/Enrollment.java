package org.university.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name="enrollments",
uniqueConstraints= {@UniqueConstraint(columnNames= {"student_id","course_id","semester_id"})})
public class Enrollment extends BaseEntity{

	@Column(nullable=false)
	private LocalDate enrollmentDate;
	
	@Column(nullable=false,length=20)
	private String status; //enrolled dropped completed
	
	//relationships
	@ManyToOne(fetch=FetchType.LAZY,optional=false)
	@JoinColumn(name="student_id",nullable=false)
	private Student student;
	
	@ManyToOne(fetch=FetchType.LAZY,optional=false)
	@JoinColumn(name="course_id",nullable=false)
	private Course course;
	
	@ManyToOne(fetch=FetchType.LAZY,optional=false)
	@JoinColumn(name="semester_id",nullable=false)
	private Semester semester;
	
	public Enrollment() {}

	public LocalDate getEnrollmentDate() {
		return enrollmentDate;
	}

	public void setEnrollmentDate(LocalDate enrollmentDate) {
		this.enrollmentDate = enrollmentDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	public Course getCourse() {
		return course;
	}

	public void setCourse(Course course) {
		this.course = course;
	}

	public Semester getSemester() {
		return semester;
	}

	public void setSemester(Semester semester) {
		this.semester = semester;
	}
	
}

