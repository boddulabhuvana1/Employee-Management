package com.company.ems.specification;

import org.springframework.data.jpa.domain.Specification;

import com.company.ems.entity.Employee;

public class EmployeeSpecification {
	public static Specification<Employee> hasName(String name) {
		return (root, query, criteriaBuilder) -> criteriaBuilder.like(criteriaBuilder.lower(root.get("name")),
				"%" + name.toLowerCase() + "%");
	}

	public static Specification<Employee> hasDepartment(String department) {

		return (root, query, criteriaBuilder) -> criteriaBuilder.equal(criteriaBuilder.lower(root.get("department").get("name")),
				department.toLowerCase());
	}

	public static Specification<Employee> hasSalaryGreaterThanOrEqual(Double salary) {

		return (root, query, criteriaBuilder) -> criteriaBuilder.greaterThanOrEqualTo(root.get("salary"), salary);
	}
}