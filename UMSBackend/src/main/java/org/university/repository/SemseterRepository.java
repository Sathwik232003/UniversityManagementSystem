package org.university.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.university.entity.Semester;

@Repository
public interface SemseterRepository extends JpaRepository<Semester,Long>{
	Optional<Semester>findBySemesterNumberAndAcademicYear(Integer semesterNumber,Integer academicYear);

}
