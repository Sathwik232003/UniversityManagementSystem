package org.university.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.university.entity.Faculty;

@Repository
public interface FacultyRepository  extends JpaRepository<Faculty,Long>{
	Optional<Faculty>findByEmployeeId(String employeeId);
	List<Faculty> findByDepartment_Id(Long departmentId);
	List<Faculty> findByDepartment_DepartmentCode(String departmentCode);
}
