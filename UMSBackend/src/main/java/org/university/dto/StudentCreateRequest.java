package org.university.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.*;

public class StudentCreateRequest {

	@NotBlank
	private String rollNumber;
	
	@NotBlank
	private String firstName;
	
	@NotBlank
	private String lastName;
	
	@NotNull
	private LocalDate dateOfBirth;
	
	
	@NotNull
	@Min(2000)
	private Integer admissionyear;
	
	
	@NotBlank
	@Pattern(regexp="\\d{10}",message="Phone number must be 10 digits")
	private String phoneNumber;
	
	
	@Email
	@NotBlank
	private String email;
	
	@NotNull
	private Long departmentId;
	
	@NotNull
	private Long userId;

	//getters and setters
	public String getRollNumber() {
		return rollNumber;
	}

	public void setRollNumber(String rollNumber) {
		this.rollNumber = rollNumber;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public LocalDate getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(LocalDate dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public Integer getAdmissionyear() {
		return admissionyear;
	}

	public void setAdmissionyear(Integer admissionyear) {
		this.admissionyear = admissionyear;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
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
