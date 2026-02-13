package org.university.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.university.entity.Department;
import org.university.service.DepartmentService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@SecurityRequirement(name = "BearerAuth")
@RequestMapping("/api/university/departments")
public class DepartmentController {
	private final DepartmentService departmentService;
	
	public DepartmentController(DepartmentService departmentService) {
		this.departmentService=departmentService;
		
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public Department createDepartment(@RequestBody Department department) {
		System.out.println(department);
		return departmentService.createDepartment(department);
		
	}
	
	@GetMapping("/{id}")
	public Department getDepartment(@PathVariable Long id) {
		return departmentService.getDepartmentById(id);
	}
	
	@GetMapping
	public List<Department> getAllDepartments(){
		return departmentService.getAllDepartments();
	}

}
