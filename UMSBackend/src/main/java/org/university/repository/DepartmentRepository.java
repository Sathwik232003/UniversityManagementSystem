package org.university.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.university.entity.Department;

@Repository
public interface DepartmentRepository  extends JpaRepository<Department,Long>{
	Optional<Department> findByDepartmentCode(String departmentCode);
	Optional<Department> findByDepartmentName(String departmentName);

}
