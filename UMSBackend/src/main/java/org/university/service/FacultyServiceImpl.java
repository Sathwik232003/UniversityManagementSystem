package org.university.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.university.dto.FacultyCreateRequest;
import org.university.entity.Department;
import org.university.entity.Faculty;
import org.university.entity.User;
import org.university.exception.DuplicateResourceException;
import org.university.exception.ResourceNotFoundException;
import org.university.repository.DepartmentRepository;
import org.university.repository.FacultyRepository;
import org.university.repository.UserRepository;

@Service
public class FacultyServiceImpl implements FacultyService{
	
	private final FacultyRepository frepo;
	private final DepartmentRepository drepo;
	private final UserRepository urepo;
	
	
	public FacultyServiceImpl(FacultyRepository frepo,DepartmentRepository drepo,UserRepository urepo) {
		this.frepo=frepo;
		this.drepo=drepo;
		this.urepo=urepo;
	}

	@Override
	public Faculty createtFaculty(FacultyCreateRequest request) {
		frepo.findByEmployeeId(request.getEmployeeId()).
		ifPresent(s->{
			throw new DuplicateResourceException("Faculty with given employeeId: already Exists");
			});

		Department department=drepo.findById(request.getDepartmentId())
					.orElseThrow(()->new ResourceNotFoundException("Department Not Found"));

		User  user=urepo.findById(request.getUserId()).
	orElseThrow(()->new ResourceNotFoundException(" user not exists"));
		Faculty fac=new Faculty();
		
		fac.setEmployeeId(request.getEmployeeId());
		fac.setName(request.getName());
		fac.setDesignation(request.getDesignation());
		fac.setJoiningDate(request.getJoiningDate());
		fac.setPhone(request.getPhone());
		fac.setEmail(request.getEmail());
		fac.setDepartment(department);
		fac.setUser(user);
		return frepo.save(fac);
	}

	@Override
	public Faculty getFacultyById(Long id) {
		return frepo.findById(id).
				orElseThrow(()->new RuntimeException("Faculty Not found"));
	}

	@Override
	public List<Faculty> getFacultiesByDepartment(Long departmentId) {
		return frepo.findByDepartment_Id(departmentId);
	}
	

	@Override
	public List<Faculty> getFacultiesByDepartmentCode(String departmentCode) {
		return frepo.findByDepartment_DepartmentCode(departmentCode);
	}

	@Override
	public List<Faculty> getAllFaculties() {
		return frepo.findAll();
	}

	
	

}
