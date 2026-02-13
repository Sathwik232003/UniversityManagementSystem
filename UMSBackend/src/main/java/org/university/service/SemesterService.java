package org.university.service;

import java.util.List;

import org.university.dto.SemesterCreateRequest;
import org.university.entity.Semester;

public interface SemesterService {

	Semester createSemester(SemesterCreateRequest request);

	List<Semester> getAllSemester();
}
