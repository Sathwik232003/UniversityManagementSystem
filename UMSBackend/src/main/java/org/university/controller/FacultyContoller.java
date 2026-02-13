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
import org.university.dto.FacultyCreateRequest;
import org.university.entity.Course;
import org.university.entity.Faculty;
import org.university.service.CourseService;
import org.university.service.FacultyService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@SecurityRequirement(name = "BearerAuth")
@RequestMapping("/api/uiversity/faculty")
public class FacultyContoller {
	private final FacultyService facultyService;
	private final CourseService courseService;
	public FacultyContoller(FacultyService facultyService,CourseService courseService) {
		this.facultyService=facultyService;
		this.courseService=courseService;
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public Faculty CreateFaculty(@RequestBody FacultyCreateRequest request) {
		return facultyService.createtFaculty(request);
	}
	
	@GetMapping("/{id}")
	public Faculty getFaculty(@PathVariable Long id) {
		return facultyService.getFacultyById(id);
	}
	
	
	@GetMapping("/department/{departmentId}")
	public List<Faculty> getFacultyByDepartment(@PathVariable Long departmentId){
		return facultyService.getFacultiesByDepartment(departmentId);
		
	}
	
	@GetMapping("/department/code/{departmentCode}")
	public List<Faculty> getFacultyByDepartmentCode(@PathVariable String departmentCode){
		return facultyService.getFacultiesByDepartmentCode(departmentCode);
		
	}
	
	@GetMapping
	public List<Faculty> getAllFaculties(){
		return facultyService.getAllFaculties();
	}
	
	@GetMapping("/courses/{facultyId}")
	public List<Course> getAllCourses(@PathVariable Long facultyId){
		return courseService.getCourseByFacultyId(facultyId);
		
	}
	
}
