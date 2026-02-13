package org.university.service;

import java.util.List;
import java.util.Optional;

import org.university.dto.StudentCreateRequest;
import org.university.entity.Student;

public interface StudentService {
	Student createStudent(StudentCreateRequest request);
	
	List<Student> getStudentsByDepartment(Long departmentId);
	List<Student> getAllStudents();
	

	List<Student> findByFirstNameIgnoreCase(String firstName);
	List<Student> findByLastNameIgnoreCase(String lastName);
	Optional<Student> findByFirstNameIgnoreCaseAndLastNameIgnoreCase(String firstName,String lastName);

	Student getStudentByRollNumber(String rollno);

	Student getStudentById(Long id);
}
