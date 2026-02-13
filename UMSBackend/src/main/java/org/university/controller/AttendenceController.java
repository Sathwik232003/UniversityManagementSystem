package org.university.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.university.dto.AttendenceCreateRequest;
import org.university.dto.CourseCreateRequest;
import org.university.entity.Attendance;
import org.university.entity.Course;
import org.university.service.AttendenceService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;

@RestController
@SecurityRequirement(name = "BearerAuth")
@RequestMapping("/api/university/attendance")
public class AttendenceController {
	
	@Autowired
	private AttendenceService aservice;
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public Attendance createCourse(@Valid @RequestBody AttendenceCreateRequest request) {
			return aservice.createAttendance(request);
	}

}
