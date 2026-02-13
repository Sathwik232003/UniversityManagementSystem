package org.university.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.university.entity.Attendance;

@Repository
public interface AttendenceRepository extends JpaRepository<Attendance,Long>{
	List<Attendance> findByStudent_Id(Long studentId);
	List<Attendance> findByCourse_Id(Long courseId);
	List<Attendance> findByCourse_IdAndAttendanceDate(
			Long courseId,
			LocalDate attendanceDate
			);

}
