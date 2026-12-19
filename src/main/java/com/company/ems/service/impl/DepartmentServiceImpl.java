package com.company.ems.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.company.ems.dto.DepartmentDTO;
import com.company.ems.dto.EmployeeDTO;
import com.company.ems.entity.Department;
import com.company.ems.entity.Employee;
import com.company.ems.exception.ResourceNotFoundException;
import com.company.ems.repository.DepartmentRepository;
import com.company.ems.service.DepartmentService;

@Service
public class DepartmentServiceImpl implements DepartmentService {

	@Autowired
	DepartmentRepository departmentRepository;

	@Override
	public List<EmployeeDTO> getEmployeesByDepartmentId(Long departmentId) {
		Department department = departmentRepository.findByIdwithEmployees(departmentId)
				.orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + departmentId));
		return department.getEmployees().stream().map(this::convertToDTO).collect(Collectors.toList());

	}

	@Override
	public List<DepartmentDTO> getAllDepartmentsWithEmployees() {
		List<Department> departments = departmentRepository.findAllWithEmployees();
		return departments.stream().map(dep -> {
			List<EmployeeDTO> employees = dep.getEmployees().stream().map(this::convertToDTO)
					.collect(Collectors.toList());
			DepartmentDTO departmentDTO = new DepartmentDTO();
			departmentDTO.setId(dep.getId());
			departmentDTO.setName(dep.getName());
			departmentDTO.setEmployees(employees);

			return departmentDTO;
		}).collect(Collectors.toList());

	}
	
	@Override
	public void deleteDepartment(Long id) {
		Department department= departmentRepository.findById(id)
				.orElseThrow(()->new ResourceNotFoundException("Department not found with id::"+ id));
		departmentRepository.delete(department);
	}

	private EmployeeDTO convertToDTO(Employee employee) {

		EmployeeDTO dto = new EmployeeDTO();

		dto.setId(employee.getId());
		dto.setName(employee.getName());
		dto.setEmail(employee.getEmail());
		dto.setDepartment(employee.getDepartment().getName());
		dto.setSalary(employee.getSalary());

		return dto;
	}

}
