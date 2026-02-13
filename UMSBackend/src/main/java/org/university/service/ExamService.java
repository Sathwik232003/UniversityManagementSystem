package org.university.service;

import org.university.dto.ExamCreateRequest;
import org.university.entity.Exam;

public interface ExamService {
	Exam createExam(ExamCreateRequest req);

}
