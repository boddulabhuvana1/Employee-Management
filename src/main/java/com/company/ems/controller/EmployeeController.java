package com.company.ems.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.company.ems.dto.EmployeeDTO;
import com.company.ems.dto.EmployeeRequestDTO;
import com.company.ems.service.EmployeeService;

@RestController
@RequestMapping("api/employee")

public class EmployeeController {
	@Autowired
	private EmployeeService empService;

	@PostMapping
	public EmployeeDTO saveEmployee(@Valid @RequestBody EmployeeRequestDTO employeeRequestDTO) {
		return empService.saveEmployee(employeeRequestDTO);
	}

	@GetMapping
	public List<EmployeeDTO> getEmployees() {
		return empService.getAllEmployees();
	}

	@GetMapping("/{id:\\d+}")
	public EmployeeDTO getEmployeeById(@PathVariable Long id) {
		return empService.getEmpByid(id);
	}

	@PutMapping("/{id}")
	public EmployeeDTO updateEmployee(@PathVariable Long id,
			@Valid @RequestBody EmployeeRequestDTO employeeRequestDTO) {
		return empService.updateEmployee(id, employeeRequestDTO);
	}

	@GetMapping("/department/{department}")
	public List<EmployeeDTO> getEmployeeByDepartment(@PathVariable String department) {
		return empService.getEmpByDepartment(department);
	}

	@GetMapping("/search")
	public List<EmployeeDTO> searchEmployeeByName(@RequestParam String name) {
		return empService.searchEmployeeByName(name);
	}

	@GetMapping("/page")
	public Page<EmployeeDTO> getEmployees(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "5") int size, @RequestParam(defaultValue = "id") String sortBy,
			@RequestParam(defaultValue = "asc") String direction) {

		Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();

		Pageable pageable = PageRequest.of(page, size, sort);
		return empService.getAllEmployees(pageable);
	}

	@GetMapping("/filter")
	public Page<EmployeeDTO> filterEmployees(@RequestParam(required = false) String name,
			@RequestParam(required = false) String department, @RequestParam(required = false) Double salary,
			@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size,
			@RequestParam(defaultValue = "id") String sortBy, @RequestParam(defaultValue = "asc") String direction) {
		Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
		Pageable pageable = PageRequest.of(page, size, sort);
		return empService.filterEmployees(name, department, salary, pageable);
	}

	@GetMapping("/jpql/department/{department}")
	public List<EmployeeDTO> getEmployeesByDepartmentUsingJPQL(@PathVariable String department) {

		return empService.getEmployeesByDepartmentUsingJPQL(department);
	}

	@GetMapping("/jpql/filter")
	public List<EmployeeDTO> filterEmployeesByDepartmentAndSalary(@RequestParam String department,
			@RequestParam Double salary) {
		return empService.getEmployeesByDepartmentAndSalary(department, salary);
	}

	@GetMapping("/jpql/sort/salary")
	public List<EmployeeDTO> getAllEmployeesOrderBySalaryDesc() {
		return empService.getAllEmployeesOrderBySalaryDesc();
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteEmployee(@PathVariable Long id) {
		empService.deleteEmpByid(id);
		return ResponseEntity.ok("Employee Deleted Sucessfully");
	}

	@GetMapping("/jpql/search")
	public List<EmployeeDTO> searchEmployeesByNameUsingJPQL(@RequestParam String name) {
		return empService.getEmployeesByNameUsingJPQL(name);
	}

	@GetMapping("/native/department/{department}")
	public List<EmployeeDTO> getEmployeesByDepartmentUsingNativeSQL(@PathVariable String department) {
		return empService.getEmployeesByDepartmentUsingNativeSQL(department);
	}

	@PutMapping("/native/update-department/{id}")
	public ResponseEntity<String> updateEmployeeBydepartment(@PathVariable Long id, @RequestParam String department) {
		int updatedRows = empService.updateEmployeeDepartment(id, department);
		if (updatedRows == 0) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok("Employee department updated successfully");
	}

	@DeleteMapping("/jpql/delete/{id}")
	public ResponseEntity<String> deleteEmployeeUsingJPQL(@PathVariable Long id) {
		int deletedRows = empService.deleteEmployeeUsingJPQL(id);
		if (deletedRows == 0) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok("Employee deleted successfully");
	}
}
