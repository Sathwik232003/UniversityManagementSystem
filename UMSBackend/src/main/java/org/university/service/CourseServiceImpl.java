package org.university.service;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery.FetchableFluentQuery;
import org.springframework.stereotype.Service;
import org.university.dto.CourseCreateRequest;
import org.university.entity.Course;
import org.university.entity.Department;
import org.university.entity.Faculty;
import org.university.entity.Semester;
import org.university.exception.DuplicateResourceException;
import org.university.exception.ResourceNotFoundException;
import org.university.repository.CourseRepository;
import org.university.repository.DepartmentRepository;
import org.university.repository.FacultyRepository;
import org.university.repository.SemseterRepository;

@Service
public  class CourseServiceImpl implements CourseService {

	
	private final CourseRepository crepo;
	private final DepartmentRepository drepo;
	private final FacultyRepository frepo;
	private final SemseterRepository srepo;
	
	public CourseServiceImpl(CourseRepository crepo,DepartmentRepository drepo,FacultyRepository frepo,
			SemseterRepository srepo) {
		this.crepo=crepo;
		this.drepo=drepo;
		this.frepo=frepo;
		this.srepo=srepo;
		
	}
	@Override
	public Course createCourse(CourseCreateRequest request) {
		crepo.findByCourseCode(request.getCourseCode())
			.ifPresent(c->{throw new DuplicateResourceException("Course Already Exits ");});
		Department dept=drepo.findById(request.getDepartmentId())
					.orElseThrow(()->new ResourceNotFoundException("Department Not found"));
		Faculty faculty=frepo.findById(request.getFacultyId())
				.orElseThrow(()->new ResourceNotFoundException("Faculty Not Found"));
		
		Semester semester=srepo.findById(request.getSemseterId())
				.orElseThrow(()->new ResourceNotFoundException("Semester Not Found"));
		
		Course course=new Course();
		course.setCourseCode(request.getCourseCode());
		course.setCourseName(request.getCoureseName());
		course.setDepartment(dept);;
		course.setFaculty(faculty);
		course.setSemester(semester);
		course.setCredits(request.getCredits());
		course.setCourseType(request.getCourseType());
		
		return crepo.save(course);
	}
	@Override
	public List<Course> getAllCourses() {
		return crepo.findAll();
	}
	@Override
	public List<Course> getCourseByFacultyId(Long facultyId) {
		return crepo.findByFaculty_Id(facultyId);
	}

	


	

}
