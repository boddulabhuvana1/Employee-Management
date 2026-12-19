package com.company.ems.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.company.ems.dto.EmployeeDTO;
import com.company.ems.dto.EmployeeRequestDTO;

public interface EmployeeService {

	EmployeeDTO saveEmployee(EmployeeRequestDTO employeeRequestDTO);

	List<EmployeeDTO> getAllEmployees();

	EmployeeDTO getEmpByid(Long id);

	EmployeeDTO updateEmployee(Long id, EmployeeRequestDTO employeeRequestDTO);

	List<EmployeeDTO> getEmpByDepartment(String Department);

	List<EmployeeDTO> searchEmployeeByName(String name);

	Page<EmployeeDTO> getAllEmployees(Pageable pageable);

	Page<EmployeeDTO> filterEmployees(String name, String department, Double salary, Pageable pageable);

	List<EmployeeDTO> getEmployeesByDepartmentUsingJPQL(String department);

	List<EmployeeDTO> getEmployeesByNameUsingJPQL(String name);

	List<EmployeeDTO> getEmployeesByDepartmentAndSalary(String department, Double salary);
	
	List<EmployeeDTO> getAllEmployeesOrderBySalaryDesc();
	
	List<EmployeeDTO> getEmployeesByDepartmentUsingNativeSQL(String department);
	
	int updateEmployeeDepartment(Long id, String department);
	
	int deleteEmployeeUsingJPQL(Long id);

	void deleteEmpByid(Long id);

}
