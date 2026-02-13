package org.university.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.university.dto.ExamCreateRequest;
import org.university.dto.FacultyCreateRequest;
import org.university.entity.Exam;
import org.university.service.ExamService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@SecurityRequirement(name = "BearerAuth")
@RequestMapping("/api/university/exams")
public class ExamController {
	
	@Autowired
	public ExamService es;
	
	@PostMapping()
	@ResponseStatus(HttpStatus.CREATED)
	public Exam CreateExam(@RequestBody ExamCreateRequest request) {
			System.out.println(request.getExamType()+" "+request.getExamDate()+" "+request.getSemester_id()+" "+request.getCourse_id()+""+request.getMaxMarks());
		return es.createExam(request);
		
	}
	
}
