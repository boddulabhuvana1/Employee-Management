package com.company.ems.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.company.ems.entity.Employee;
import com.company.ems.repository.EmployeeRepository;
import com.company.ems.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	public EmployeeRepository empRepository;

	@Override
	public Employee saveEmployee(Employee employee) {
		return empRepository.save(employee);
	}

	@Override
	public List<Employee> getAllEmployees() {
		return empRepository.findAll();
	}

	@Override
	public Employee getEmpByid(Long id) {
		return empRepository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
	}

	@Override
	public Employee updateEmployee(Long id, Employee employee) {
		Employee existingEmployee = empRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
		existingEmployee.setName(employee.getName());
		existingEmployee.setEmail(employee.getEmail());
		existingEmployee.setDepartment(employee.getDepartment());
		existingEmployee.setSalary(employee.getSalary());

		return empRepository.save(existingEmployee);

	}

	@Override
	public void deleteEmpByid(Long id) {

		Employee employee = empRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
		
		empRepository.delete(employee);

	}

}
