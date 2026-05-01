package com.CourierManagement.CourierSystem.Employee;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepo extends JpaRepository<EmployeeEntity, Long>{

	List<EmployeeEntity> findByActiveTrue();
	
}  
