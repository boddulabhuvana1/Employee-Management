package com.company.ems.service;

import java.util.List;

import com.company.ems.entity.Employee;

public interface EmployeeService {
	
	Employee saveEmployee(Employee employee);
	
	List<Employee> getAllEmployees();
	
	Employee getEmpByid(Long id);
	
	Employee updateEmployee(Long id, Employee employee);
	
	void deleteEmpByid(Long id);
}
