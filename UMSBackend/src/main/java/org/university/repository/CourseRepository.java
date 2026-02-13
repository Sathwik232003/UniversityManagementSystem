package org.university.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.university.entity.Course;

@Repository
public interface CourseRepository extends JpaRepository<Course,Long>{
	
	Optional<Course> findByCourseCode(String courseCode);
	List<Course> findByDepartment_Id(Long departmentId);
	List<Course> findByFaculty_Id(Long facultyId);
	

}
