package org.university.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.university.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {
	Optional<Student> findByRollNumber(String rollNumber);
	List<Student> findByDepartment_Id(Long departmentId);
	List<Student> findByFirstNameIgnoreCase(String firstName);
	List<Student> findByLastNameIgnoreCase(String lastName);
	Student getStudentById(Long id);
	Student getStudentByRollNumber(String rollno);
	Optional<Student> findByFirstNameIgnoreCaseAndLastNameIgnoreCase(String firstName,String lastName);

}
