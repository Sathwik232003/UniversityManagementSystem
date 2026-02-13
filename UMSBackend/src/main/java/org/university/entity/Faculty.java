package org.university.entity;


import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="faculties")
public class Faculty extends BaseEntity{
	
	@Column(nullable=false,length=20,unique=true)
	private String employeeId;
	
	@Column(nullable=false,length=100)
	private String name;
	
	@Column(nullable=false,length=50)
	private String designation;
	
	@Column(nullable=false)
	private LocalDate joiningDate;
	
	@Column(nullable=false,length=15)
	private String phone;
	
	@Column(nullable=false,unique=true)
	private String email;
	
	//relationships
	
	@ManyToOne(fetch=FetchType.LAZY,optional=false)
	@JoinColumn(name="department_id",nullable=false)
	private Department department;
	
	
	@OneToOne(fetch=FetchType.LAZY,optional=false)
	@JoinColumn(name="user_id",nullable=false,unique=true)
	private User user;
	
	public Faculty() {}

	public String getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public LocalDate getJoiningDate() {
		return joiningDate;
	}

	public void setJoiningDate(LocalDate joiningDate) {
		this.joiningDate = joiningDate;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Department getDepartment() {
		return department;
	}

	public void setDepartment(Department department) {
		this.department = department;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}
	

}
