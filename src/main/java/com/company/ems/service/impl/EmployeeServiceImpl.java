package com.company.ems.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.company.ems.dto.EmployeeDTO;
import com.company.ems.dto.EmployeeRequestDTO;
import com.company.ems.entity.Department;
import com.company.ems.entity.Employee;
import com.company.ems.exception.ResourceNotFoundException;
import com.company.ems.repository.DepartmentRepository;
import com.company.ems.repository.EmployeeRepository;
import com.company.ems.service.EmployeeService;
import com.company.ems.specification.EmployeeSpecification;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	public EmployeeRepository empRepository;

	@Autowired
	private ModelMapper modelMapper;

	@Autowired
	private DepartmentRepository departmentRepository;

	@Override
	public EmployeeDTO saveEmployee(EmployeeRequestDTO employeeRequestDTO) {
		Employee employee = new Employee();
		employee.setName(employeeRequestDTO.getName());
		employee.setEmail(employeeRequestDTO.getEmail());
		employee.setSalary(employeeRequestDTO.getSalary());
		Department department = getDepartment(employeeRequestDTO.getDepartment());
		employee.setDepartment(department);
		Employee savedEmployee = empRepository.save(employee);
		return convertToDTO(savedEmployee);
	}

	@Transactional(readOnly = true)
	@Override
	public List<EmployeeDTO> getAllEmployees() {
		List<Employee> employees = empRepository.findAll();
		return employees.stream().map(this::convertToDTO).collect(Collectors.toList());
	}

	@Transactional(readOnly = true)
	@Override
	public EmployeeDTO getEmpByid(Long id) {
		Employee empById = empRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
		return convertToDTO(empById);
	}

	@Override
	public EmployeeDTO updateEmployee(Long id, EmployeeRequestDTO employeeRequestDTO) {
		Employee existingEmployee = empRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
		existingEmployee.setName(employeeRequestDTO.getName());
		existingEmployee.setEmail(employeeRequestDTO.getEmail());
		existingEmployee.setSalary(employeeRequestDTO.getSalary());
		Department department = getDepartment(employeeRequestDTO.getDepartment());
		existingEmployee.setDepartment(department);
		Employee updateEmp = empRepository.save(existingEmployee);
		return convertToDTO(updateEmp);

	}

	@Transactional(readOnly = true)
	@Override
	public List<EmployeeDTO> getEmpByDepartment(String department) {
		List<Employee> emp = empRepository.findByDepartment_NameIgnoreCase(department);
		return emp.stream().map(this::convertToDTO).collect(Collectors.toList());
	}

	@Transactional(readOnly = true)
	@Override
	public List<EmployeeDTO> searchEmployeeByName(String name) {
		List<Employee> emp = empRepository.findByNameContaining(name);
		return emp.stream().map(this::convertToDTO).collect(Collectors.toList());

	}

	@Transactional(readOnly = true)
	@Override
	public Page<EmployeeDTO> getAllEmployees(Pageable pageable) {
		Page<Employee> emPage = empRepository.findAll(pageable);
		return emPage.map(this::convertToDTO);
	}

	@Transactional(readOnly = true)
	@Override
	public Page<EmployeeDTO> filterEmployees(String name, String department, Double salary, Pageable pageable) {
		Specification<Employee> specification = Specification.where(null);

		if (name != null && !name.trim().isEmpty()) {
			specification = specification.and(EmployeeSpecification.hasName(name));
		}

		if (department != null && !department.trim().isEmpty()) {
			specification = specification.and(EmployeeSpecification.hasDepartment(department));
		}
		if (salary != null) {
			specification = specification.and(EmployeeSpecification.hasSalaryGreaterThanOrEqual(salary));
		}

		Page<Employee> emPage = empRepository.findAll(specification, pageable);
		return emPage.map(this::convertToDTO);
	}

	@Transactional(readOnly = true)
	@Override
	public List<EmployeeDTO> getEmployeesByDepartmentUsingJPQL(String department) {
		List<Employee> employees = empRepository.findEmployeesByDepartmentUsingJPQL(department);
		return employees.stream().map(this::convertToDTO).collect(Collectors.toList());
	}

	@Transactional(readOnly = true)
	@Override
	public List<EmployeeDTO> getEmployeesByNameUsingJPQL(String name) {
		List<Employee> employees = empRepository.findByNameContainingUsingJPQL(name);
		return employees.stream().map(this::convertToDTO).collect(Collectors.toList());
	}

	@Transactional(readOnly = true)
	@Override
	public List<EmployeeDTO> getEmployeesByDepartmentAndSalary(String department, Double salary) {
		List<Employee> employees = empRepository.findEmployeesByDepartmentAndSalary(department, salary);
		return employees.stream().map(this::convertToDTO).collect(Collectors.toList());
	}

	@Transactional(readOnly = true)
	@Override
	public List<EmployeeDTO> getAllEmployeesOrderBySalaryDesc() {
		List<Employee> employees = empRepository.findAllEmployeesOrderBySalaryDesc();
		return employees.stream().map(this::convertToDTO).collect(Collectors.toList());
	}

	@Override
	public void deleteEmpByid(Long id) {
		Employee employee = empRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
		empRepository.delete(employee);

	}

	@Transactional(readOnly = true)
	@Override
	public List<EmployeeDTO> getEmployeesByDepartmentUsingNativeSQL(String department) {
		List<Employee> employees = empRepository.findEmployeesByDepartmentUsingNativeSQL(department);
		return employees.stream().map(this::convertToDTO).collect(Collectors.toList());
	}

	@Override
	public int updateEmployeeDepartment(Long id, String department) {
		if (empRepository.existsById(id)) {
			throw new ResourceNotFoundException("Employee not found with id::" + id);
		}
		getDepartment(department);
		return empRepository.updateEmployeeDepartment(id, department);
	}

	@Override
	public int deleteEmployeeUsingJPQL(Long id) {
		return empRepository.deleteEmployeeUsingJPQL(id);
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

	private Department getDepartment(String departmentName) {

		return departmentRepository.findByNameIgnoreCase(departmentName)
				.orElseThrow(() -> new ResourceNotFoundException("Department not found: " + departmentName));
	}
}
