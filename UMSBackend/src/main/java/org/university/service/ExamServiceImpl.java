package org.university.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.university.dto.ExamCreateRequest;
import org.university.entity.Course;
import org.university.entity.Exam;
import org.university.entity.Semester;
import org.university.repository.CourseRepository;
import org.university.repository.ExamRepository;
import org.university.repository.SemseterRepository;

@Service
public class ExamServiceImpl implements ExamService{

	@Autowired
	private ExamRepository erepo;
	
	@Autowired
	private CourseRepository crepo;
	
	@Autowired
	private SemseterRepository srepo;
	
	
	@Override
	public Exam createExam(ExamCreateRequest req) {
		Exam e1=new Exam();
		e1.setExamType(req.getExamType());
		e1.setMaxMarks(req.getMaxMarks());
		Optional<Course> c=crepo.findById(req.getCourse_id());
		e1.setCourse(c.get()); 
		Optional<Semester> s=srepo.findById(req.getSemester_id());
		e1.setSemester(s.get());
	    e1.setExamDate(req.getExamDate());
		erepo.save(e1);
		System.out.println(e1);
		return e1;
		
	}

}
