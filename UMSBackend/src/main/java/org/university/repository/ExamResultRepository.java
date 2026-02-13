package org.university.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.university.entity.ExamResult;

@Repository
public interface ExamResultRepository extends JpaRepository<ExamResult,Long>{
	List<ExamResult> findByStudent_Id(Long studentId);
	List<ExamResult> findByCourse_Id(Long courseId);
	List<ExamResult> findByExam_Id(Long examId);

}
