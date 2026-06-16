package com.learn.employee.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.learn.employee.entity.Employee;


public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
	
}