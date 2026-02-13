package org.university.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.university.dto.AttendenceCreateRequest;
import org.university.entity.Attendance;
import org.university.entity.Course;
import org.university.entity.Faculty;
import org.university.entity.Student;
import org.university.repository.AttendenceRepository;
import org.university.repository.CourseRepository;
import org.university.repository.FacultyRepository;
import org.university.repository.StudentRepository;

@Service
public class AttendanceServiceImpl implements AttendenceService {

	@Autowired
	private AttendenceRepository arepo;
	
	@Autowired
	private CourseRepository crepo;
	
	@Autowired
	private StudentRepository srepo;
	
	@Autowired
	private FacultyRepository frepo;
	@Override
	public Attendance createAttendance(AttendenceCreateRequest req) {
		Attendance a=new Attendance();
		
		Optional<Course> c=crepo.findById(req.getCourseId());
		Optional<Student> s=srepo.findById(req.getStudentId());
		Optional<Faculty> f=frepo.findById(req.getFacultyId());
		a.setAttendanceDate(req.getAttendenceDate());
		a.setStatus(req.getStatus());
		a.setCourse(c.get());
		a.setFaculty(f.get());
		a.setStudent(s.get());
		arepo.save(a);
		return a;
	
		
	}

}
