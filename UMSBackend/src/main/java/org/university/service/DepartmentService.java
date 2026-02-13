package org.university.service;

import java.util.List;

import org.university.entity.Department;

public interface DepartmentService {
	Department createDepartment(Department department);
	Department getDepartmentById(Long id);
	List<Department> getAllDepartments();
	

}
