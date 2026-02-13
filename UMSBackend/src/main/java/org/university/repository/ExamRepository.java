package org.university.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.university.entity.Exam;

@Repository
public interface ExamRepository extends JpaRepository<Exam,Long>{
	List<Exam> findByCourse_Id(Long courseId);
	List<Exam> findBySemester_Id(Long semesterId);

}
