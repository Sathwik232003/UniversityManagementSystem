package org.university.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.university.dto.StudentCreateRequest;


import org.university.entity.Student;
import org.university.service.StudentService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;

@RestController
@SecurityRequirement(name = "BearerAuth")
@RequestMapping("/api/university/students")
public class StudentController {
	private final StudentService studentService;
	
	public StudentController(StudentService studentService) {
		this.studentService=studentService;
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public Student createStudent(@RequestBody StudentCreateRequest request) {
		System.out.println("hello");
		System.out.println(request.getFirstName());
		return studentService.createStudent(request);
		
	}
	

	
	@GetMapping("/department/{departmentId}")
	public List<Student> getStudentsByDepartment(@PathVariable Long departmentId){
		return studentService.getStudentsByDepartment(departmentId);
	}
	
	@GetMapping
	public List<Student> getAllStudents(){
		return studentService.getAllStudents();
	}
	
	@GetMapping("/{rollNumber}")
	public Student getStudentByRolNo(@PathVariable   String rollNumber){
		
		Student student= studentService.getStudentByRollNumber(rollNumber);
		System.out.println(student);
		return student;
		
	}
	
	@GetMapping("/firstname/{firstName}")
	public List<Student> findByFirstName(@PathVariable String firstName){
		return studentService.findByFirstNameIgnoreCase(firstName);
	}
	
	@GetMapping("/lastname/{lastName}")
	public List<Student> findByLastName(@PathVariable String lastName){
		return studentService.findByLastNameIgnoreCase(lastName);
		
	}
	
	@GetMapping("/fullname")
	public Student getStudentByFirstNameAndLastName(@RequestParam String firstName,@RequestParam String lastName) {
		
		Optional<Student> student= studentService.findByFirstNameIgnoreCaseAndLastNameIgnoreCase(firstName,lastName);
		return student.get();
	}
 	

}
