package org.university.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.university.entity.Department;
import org.university.exception.DuplicateResourceException;
import org.university.exception.ResourceNotFoundException;
import org.university.repository.DepartmentRepository;

@Service
public class DepartmentServiceImpl implements DepartmentService{
	
	private final DepartmentRepository drepo;
	
	public DepartmentServiceImpl(DepartmentRepository drepo) {
		this.drepo=drepo;
	}

	@Override
	public Department createDepartment(Department department) {
		drepo.findByDepartmentCode(department.getDepartmentCode())
									.ifPresent(d->{
										throw new DuplicateResourceException("Department Code already Exists");
									});
		return drepo.save(department);
		
	}

	@Override
	public Department getDepartmentById(Long id) {
		
		return drepo.findById(id).
				orElseThrow(()->new ResourceNotFoundException("Department Not Found"));
	}

	@Override
	public List<Department> getAllDepartments() {
		
		return drepo.findAll();
	}

	
}
