package org.university.service;

import java.util.List;

import org.university.dto.FacultyCreateRequest;
import org.university.entity.Faculty;

public interface FacultyService {
	Faculty createtFaculty(FacultyCreateRequest request);
	Faculty getFacultyById(Long id);
	List<Faculty> getFacultiesByDepartment(Long departmentId);
	List<Faculty> getAllFaculties();
	List<Faculty> getFacultiesByDepartmentCode(String departmentCode);

}
