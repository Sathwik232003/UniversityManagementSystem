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
import org.university.dto.EnrollmentRequest;
import org.university.entity.Enrollment;
import org.university.service.EnrollmentService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@SecurityRequirement(name = "BearerAuth")
@RequestMapping("/api/university/enrollments")
public class EnrollmentController {
	
	private final EnrollmentService enrollmentService;
	
	public EnrollmentController( EnrollmentService enrollmentService) {
		this.enrollmentService=enrollmentService;
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public Enrollment enrollStudent(@RequestBody EnrollmentRequest enrollmentRequest) {
		return enrollmentService.enrollStudent(enrollmentRequest);
	}
	
	@GetMapping("/student/{studentId}")
	public List<Enrollment> getEnrollmentsByStudent(@PathVariable Long studentId){
		return enrollmentService.getEnrollmentsByStudent(studentId);
		
	}

}
