package org.university.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;

public class FacultyCreateRequest {

	@NotBlank(message="Employee Id is required")
	private String employeeId;
	
	@NotBlank(message="Faculty is required")
	private String name;
	
	@NotBlank(message="designation is required")
	private String designation;
	
	@NotBlank(message="Joining Date is required")
	private LocalDate joiningDate;
	
	@NotBlank(message="Phone Number is required")
	private String phone;
	
	private String email;
	
	private Long departmentId;
	
	private Long userId;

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

	public Long getDepartmentId() {
		return departmentId;
	}

	public void setDepartmentId(Long departmentId) {
		this.departmentId = departmentId;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}
	
	
	
	
}
