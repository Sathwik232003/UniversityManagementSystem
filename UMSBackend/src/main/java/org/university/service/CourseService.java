package org.university.service;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import org.university.dto.CourseCreateRequest;
import org.university.entity.Course;


public interface CourseService {
	
	Course createCourse(CourseCreateRequest request);
	
	List<Course> getAllCourses();
	
	List<Course> getCourseByFacultyId(Long facultyId);

}
