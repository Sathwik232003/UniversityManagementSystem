package org.university.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="courses")
public class Course extends BaseEntity{
	
	@Column(unique=true,nullable=false,length=20)
	private String courseCode;
	
	@Column(nullable=false,length=100)
	private String courseName;
	
	@Column(nullable=false)
	private Integer credits;
	
	@Column(nullable=false,length=20)
	private String courseType; //core or elective
	
	//relationships
	
	@ManyToOne(fetch=FetchType.LAZY,optional=false)
	@JoinColumn(name="department_id",nullable=false)
	private Department department;
	
	
	@ManyToOne(fetch=FetchType.LAZY,optional=false)
	@JoinColumn(name="faculty_id",nullable=false)
	private Faculty faculty;
	
	@ManyToOne(fetch=FetchType.LAZY,optional=false)
	@JoinColumn(name="semester_id",nullable=false)
	private Semester semester;
	
	public Course() {}
	
	public String getCourseCode() {
		return courseCode;
	}


	public void setCourseCode(String courseCode) {
		this.courseCode = courseCode;
	}


	public String getCourseName() {
		return courseName;
	}


	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}


	public Integer getCredits() {
		return credits;
	}


	public void setCredits(Integer credits) {
		this.credits = credits;
	}


	public String getCourseType() {
		return courseType;
	}


	public void setCourseType(String courseType) {
		this.courseType = courseType;
	}


	public Department getDepartment() {
		return department;
	}


	public void setDepartment(Department department) {
		this.department = department;
	}


	public Faculty getFaculty() {
		return faculty;
	}


	public void setFaculty(Faculty faculty) {
		this.faculty = faculty;
	}


	public Semester getSemester() {
		return semester;
	}


	public void setSemester(Semester semester) {
		this.semester = semester;
	}
	
	
	
	
	
}
