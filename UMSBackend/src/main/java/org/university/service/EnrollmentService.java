package org.university.service;

import java.util.List;

import org.university.dto.EnrollmentRequest;
import org.university.entity.Enrollment;

public interface EnrollmentService {
	
	Enrollment enrollStudent(EnrollmentRequest enrollmentRequest);
	List<Enrollment> getEnrollmentsByStudent(Long studentId);
	

}
