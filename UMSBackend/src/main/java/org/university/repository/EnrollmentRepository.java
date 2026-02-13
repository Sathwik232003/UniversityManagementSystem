package org.university.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.university.entity.Enrollment;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment,Long>{
	Optional<Enrollment>findByStudent_IdAndCourse_IdAndSemester_Id(
			Long studentId,
			Long courseId,
			Long semesterId
			
			);
	List<Enrollment> findByStudent_Id(Long studentId);
	List<Enrollment> findByCourse_Id(Long courseId);
}
