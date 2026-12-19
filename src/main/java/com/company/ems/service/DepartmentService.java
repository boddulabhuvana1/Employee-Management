package com.company.ems.service;

import java.util.List;

import com.company.ems.dto.DepartmentDTO;
import com.company.ems.dto.EmployeeDTO;

public interface DepartmentService {

	List<EmployeeDTO> getEmployeesByDepartmentId(Long departmentId);
	
	List<DepartmentDTO> getAllDepartmentsWithEmployees();
	
	void deleteDepartment(Long id);

}
