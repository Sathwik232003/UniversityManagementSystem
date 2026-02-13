package org.university.dto;

import jakarta.validation.constraints.NotBlank;

public class DepartmentCreateRequest {
	
	@NotBlank
	private String departmentCode;
	
	@NotBlank
	private String description;

	//getters and setter
	public String getDepartmentCode() {
		return departmentCode;
	}

	public void setDepartmentCode(String departmentCode) {
		this.departmentCode = departmentCode;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
	
	

}
