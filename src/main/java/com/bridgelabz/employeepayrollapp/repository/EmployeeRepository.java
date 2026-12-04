package com.bridgelabz.employeepayrollapp.repository;

import com.bridgelabz.employeepayrollapp.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

// Section 4 - UC4: Provide database access for employee records.
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
}
