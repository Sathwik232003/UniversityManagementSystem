package org.university.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.university.dto.SemesterCreateRequest;
import org.university.entity.Semester;
import org.university.service.SemesterService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;

@RestController
@SecurityRequirement(name = "BearerAuth")
@RequestMapping("/api/university/semesters")
public class SemesterController {
	
	private final SemesterService semesterService;
	public SemesterController(SemesterService semesterService) {
		this.semesterService=semesterService;
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public Semester createSemester(@Valid @RequestBody  SemesterCreateRequest request) {
		
		return semesterService.createSemester(request);
	}
	
	@GetMapping
	@ResponseStatus(HttpStatus.OK)
	public List<Semester> getAllSemester() {
		return semesterService.getAllSemester();
	}
}
