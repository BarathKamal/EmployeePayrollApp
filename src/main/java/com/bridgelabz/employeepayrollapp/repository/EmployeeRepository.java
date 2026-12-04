package com.bridgelabz.employeepayrollapp.repository;

import com.bridgelabz.employeepayrollapp.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

/** Provides CRUD access to persisted employee records.
 * Uses Spring Data JPA operations with employee IDs as integer keys.
 */
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
}
