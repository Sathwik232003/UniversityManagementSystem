package org.university.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.university.dto.SemesterCreateRequest;
import org.university.entity.Semester;
import org.university.exception.DuplicateResourceException;
import org.university.repository.SemseterRepository;

@Service
public class SemesterServiceImpl  implements SemesterService{

	private final SemseterRepository srepo;
	public SemesterServiceImpl(SemseterRepository srepo) {
		this.srepo=srepo;
	}
	@Override
	public Semester createSemester(SemesterCreateRequest request) {
		srepo.findBySemesterNumberAndAcademicYear(request.getSemesterNumber(), request.getAcademicYear())
			.ifPresent(s->{
					throw new DuplicateResourceException("Semester already exits for this acadamic year");
			});
		
		Semester sem=new Semester();
		sem.setSemesterNumber(request.getSemesterNumber());
		sem.setStartDate(request.getStartDate());
		sem.setEndDate(request.getEndDate());
		sem.setStatus(request.getStatus());
		sem.setAcademicYear(request.getAcademicYear());
		return srepo.save(sem);
		
	}
	@Override
	public List<Semester> getAllSemester() {
		return srepo.findAll();
	}
	
}
