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
@Table(name="attendance",
uniqueConstraints= {@UniqueConstraint(columnNames= {"student_id","course_id","attendanceDate"})})
public class Attendance extends BaseEntity {
	
	@Column(nullable=false)
	private LocalDate attendanceDate;
	
	@Column(nullable=false,length=10)
	private String status; //present absent
	
	//relationships
	@ManyToOne(fetch=FetchType.LAZY,optional=false)
	@JoinColumn(name="student_id",nullable=false)
	private Student student;
	
	
	@ManyToOne(fetch=FetchType.LAZY,optional=false)
	@JoinColumn(name="course_id",nullable=false)
	private Course course;
	
	@ManyToOne(fetch=FetchType.LAZY,optional=false)
	@JoinColumn(name="faculty_id",nullable=false)
	private Faculty faculty;
	
	public Attendance() {}

	public LocalDate getAttendanceDate() {
		return attendanceDate;
	}

	public void setAttendanceDate(LocalDate attendanceDate) {
		this.attendanceDate = attendanceDate;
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

	public Faculty getFaculty() {
		return faculty;
	}

	public void setFaculty(Faculty faculty) {
		this.faculty = faculty;
	}
	
	
	

}
