package com.company.ems.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.company.ems.dto.DepartmentDTO;
import com.company.ems.dto.EmployeeDTO;
import com.company.ems.entity.Department;
import com.company.ems.repository.DepartmentRepository;
import com.company.ems.service.DepartmentService;

@RestController
@RequestMapping("api/department")

public class DepartmentController {

	@Autowired
	DepartmentService departmentService;
	
	@Autowired
	DepartmentRepository departmentRepository;

	@GetMapping("{id}/employees")
	public ResponseEntity<List<EmployeeDTO>> getEmployeesByDepartmentId(@PathVariable Long id) {
		List<EmployeeDTO> employees = departmentService.getEmployeesByDepartmentId(id);
		return ResponseEntity.ok(employees);
	}

	@GetMapping("/with-employees")
	public ResponseEntity<List<DepartmentDTO>> getAllDepartmentsWithEmployees() {
		List<DepartmentDTO> departments = departmentService.getAllDepartmentsWithEmployees();
		return ResponseEntity.ok(departments);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteDepartment(@PathVariable Long id) {
		departmentService.deleteDepartment(id);
		return ResponseEntity.ok("Department and its employees deleted successfully");
	}

	@GetMapping("/test-n-plus-one")
	public ResponseEntity<?> testNPlusOne() {
		List<Department> departments = departmentRepository.findAll();
		for (Department department : departments) {
			System.out.println("Department: " + department.getName());
			department.getEmployees().forEach(employee -> System.out.println(employee.getName()));
		}
		return ResponseEntity.ok("Check STS console for SQL queries");
	}

}
