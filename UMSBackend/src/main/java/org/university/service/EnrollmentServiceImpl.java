package org.university.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.university.dto.EnrollmentRequest;
import org.university.entity.Course;
import org.university.entity.Enrollment;
import org.university.entity.Semester;
import org.university.entity.Student;

import org.university.exception.DuplicateResourceException;
import org.university.exception.ResourceNotFoundException;
import org.university.repository.CourseRepository;
import org.university.repository.EnrollmentRepository;
import org.university.repository.SemseterRepository;
import org.university.repository.StudentRepository;

@Service
public class EnrollmentServiceImpl implements EnrollmentService{
	private final EnrollmentRepository erepo;
	private final StudentRepository studentrepo;
	private final CourseRepository crepo;
	private final SemseterRepository srepo;
	public EnrollmentServiceImpl(EnrollmentRepository erepo,StudentRepository studentrepo, CourseRepository crepo,SemseterRepository srepo ) {
		this.erepo=erepo;
		this.srepo=srepo;
		this.crepo=crepo;
		this.studentrepo=studentrepo;
	}



	@Override
	public List<Enrollment> getEnrollmentsByStudent(Long studentId) {
		return erepo.findByStudent_Id(studentId);
	}



	@Override
	public Enrollment enrollStudent(EnrollmentRequest request) {
		Student student=studentrepo.findById(request.getStudentId())
				.orElseThrow(()->new ResourceNotFoundException("Student Not Found"));
		Course course=crepo.findById(request.getCourseId())
					.orElseThrow(()->new ResourceNotFoundException("Course Not Found"));
		Semester s=srepo.findById(request.getSemseterId())
				.orElseThrow(()->new ResourceNotFoundException("Semester Not Found"));
		erepo.findByStudent_IdAndCourse_IdAndSemester_Id(student.getId(),course.getId(),s.getId()).
			ifPresent(e->{throw new DuplicateResourceException("Student already enrolled in the Course for this semester");});
		
		Enrollment enrollment=new Enrollment();
		enrollment.setStudent(student);
		enrollment.setCourse(course);
		enrollment.setSemester(s);
		enrollment.setEnrollmentDate(LocalDate.now());
		enrollment.setStatus("ENROLLED");
		return erepo.save(enrollment);
	}



}
