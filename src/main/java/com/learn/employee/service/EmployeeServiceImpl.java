package com.learn.employee.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.learn.employee.entity.Employee;
import com.learn.employee.repository.EmployeeRepository;
import com.learn.employee.exception.EmployeeNotFoundException;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public List<Employee> getAllEmployees() {
    	return employeeRepository.findAll(); 
    	}

    @Override
    public Employee getEmployeeById(Integer id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee with ID " + id + " not found"));
    }

    @Override
    public Employee addEmployee(Employee employee) { 
    	return employeeRepository.save(employee); 
    	}

    @Override
    public Employee updateEmployee(Integer id, Employee employeeDetails) {
        Employee emp = getEmployeeById(id);
        emp.setEmployeeName(employeeDetails.getEmployeeName());
        emp.setDepartment(employeeDetails.getDepartment());
        emp.setEmail(employeeDetails.getEmail());
        emp.setSalary(employeeDetails.getSalary());
        return employeeRepository.save(emp);
    }

    @Override
    public void deleteEmployee(Integer id) {
        Employee emp = getEmployeeById(id);
        employeeRepository.delete(emp);
    }
}