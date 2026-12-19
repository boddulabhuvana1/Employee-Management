package com.company.ems.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.company.ems.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long>, JpaSpecificationExecutor<Employee> {

	List<Employee> findByDepartment_NameIgnoreCase(String department);

	List<Employee> findByNameContaining(String name);

	Page<Employee> findAll(Pageable pageable);

//	Using JPQL Approach
	@Query("SELECT e FROM Employee e WHERE LOWER(e.department.name) = LOWER(:department)")
	List<Employee> findEmployeesByDepartmentUsingJPQL(@Param("department") String department);

	@Query("SELECT e FROM Employee e WHERE LOWER(e.name) LIKE LOWER(CONCAT('%', :name, '%'))")
	List<Employee> findByNameContainingUsingJPQL(@Param("name") String name);

	@Query("SELECT e FROM Employee e WHERE e.department.name=:department and  e.salary> :salary")
	List<Employee> findEmployeesByDepartmentAndSalary(@Param("department") String department,
			@Param("salary") Double salary);

	@Query("SELECT e FROM Employee e ORDER BY e.salary DESC")
	List<Employee> findAllEmployeesOrderBySalaryDesc();

//	Using Native query Approach
	@Query(value = "SELECT e.* FROM employees e " + "INNER JOIN departments d ON e.department_id = d.id "
			+ "WHERE LOWER(d.name) = LOWER(:department)", nativeQuery = true)
	List<Employee> findEmployeesByDepartmentUsingNativeSQL(@Param("department") String department);

	@Modifying
	@Transactional
	@Query(value = "UPDATE employees " + "SET department_id = (" + "SELECT id FROM departments "
			+ "WHERE LOWER(name) = LOWER(:department)" + ") " + "WHERE id = :id", nativeQuery = true)
	int updateEmployeeDepartment(@Param("id") Long id, @Param("department") String department);

	@Modifying
	@Transactional
	@Query("DELETE FROM Employee e WHERE e.id = :id")
	int deleteEmployeeUsingJPQL(@Param("id") Long id);

}
