package org.university.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.university.dto.StudentCreateRequest;
import org.university.entity.Department;
import org.university.entity.Student;
import org.university.entity.User;
import org.university.exception.DuplicateResourceException;
import org.university.exception.ResourceNotFoundException;
import org.university.repository.DepartmentRepository;
import org.university.repository.StudentRepository;
import org.university.repository.UserRepository;
import org.university.exception.ResourceNotFoundException;

@Service
public class StudentServiceImpl implements StudentService{
	
	private final StudentRepository srepo;
	private final DepartmentRepository drepo;
	private final UserRepository urepo;
	
	public StudentServiceImpl(StudentRepository srepo,DepartmentRepository drepo,UserRepository urepo) {
		this.srepo=srepo;
		this.drepo=drepo;
		this.urepo=urepo;
	}

	@Override
	public Student createStudent(StudentCreateRequest request) {
		srepo.findByRollNumber(request.getRollNumber()).
					ifPresent(s->{
						throw new DuplicateResourceException("Student with Roll Number already Exists");
						});
		
		Department department=drepo.findById(request.getDepartmentId())
								.orElseThrow(()->new ResourceNotFoundException("Department Not Found"));
		
		User  user=urepo.findById(request.getUserId()).
				orElseThrow(()->new ResourceNotFoundException(" user not exists"));
		Student student=new Student();
		student.setRollNumber(request.getRollNumber());
		student.setFirstName(request.getFirstName());
		student.setLastName(request.getLastName());
		student.setEmail(request.getEmail());
		student.setPhoneNumber(request.getPhoneNumber());
		student.setAdmissionYear(request.getAdmissionyear());
		student.setDateOfBirth(request.getDateOfBirth());
		student.setDepartment(department);
		student.setUser(user);
		
		return srepo.save(student);
		
	}

	@Override
	public Student getStudentById(Long id) {
		
		Optional<Student>student=srepo.findById(id);
		if(student.isEmpty()) throw new ResourceNotFoundException("No student found with the given rollNumber");;
		return student.get();
				
	}

	@Override
	public List<Student> getStudentsByDepartment(Long departmentId) {
		
		return srepo.findByDepartment_Id(departmentId);
	}

	@Override
	public List<Student> getAllStudents() {
		return srepo.findAll();
	}

	@Override
	public Student getStudentByRollNumber(String rollno) {
		Optional<Student> student= srepo.findByRollNumber(rollno);
		
		if(student.isEmpty()) throw new ResourceNotFoundException("No student found with the given rollNumber");
		return student.get();
	}



	@Override
	public List<Student> findByFirstNameIgnoreCase(String firstName) {
		// TODO Auto-generated method stub
		List<Student> students=srepo.findByFirstNameIgnoreCase(firstName);
		if(students.isEmpty()) {
			throw new ResourceNotFoundException("No student found with the given firstName");
		}
		return students;

	
	}

	@Override
	public List<Student> findByLastNameIgnoreCase(String lastName) {
		List<Student> students=srepo.findByLastNameIgnoreCase(lastName);
		if(students.isEmpty()) {
			throw new ResourceNotFoundException("No student found with the given firstName");
		}
		return students;
	}

	@Override
	public Optional<Student> findByFirstNameIgnoreCaseAndLastNameIgnoreCase(String firstName, String lastName) {
		Optional<Student>student= srepo.findByFirstNameIgnoreCaseAndLastNameIgnoreCase(firstName, lastName);
		if(student.isEmpty()) throw new ResourceNotFoundException("No student found with the given firstName");
		return student;
		
					
		
	}
	
		
}






