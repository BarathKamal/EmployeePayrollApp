
package com.bridgelabz.employeepayrollapp.service;

import com.bridgelabz.employeepayrollapp.entity.Employee;
import com.bridgelabz.employeepayrollapp.exception.EmployeePayrollException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/** Stores employee records and provides payroll operations.
 * Manages IDs and in-memory employee data for this use case.
 */
@Slf4j // sec3 - uc2: use lombok library for logging
@Service
public class EmployeeService {

    // Holds employee records in memory for this use case.
    private final List<Employee> employees = new ArrayList<>();

    // Tracks the next ID to assign to a new employee.
    private int nextId = 1;

    // Adds an employee and assigns its next ID.
    public Employee addEmployee(Employee employee) {
        log.info("Creating employee");

        employee.setId(nextId++);
        employees.add(employee);

        log.info("Employee created successfully with ID: " + employee.getId());
        return employee;
    }

    // Section 4 - UC3: Get an employee or throw a user-friendly not-found exception.
    public Employee getEmployee(int id) {
        log.debug("Fetching employee with ID: " + id);
        return employees.stream()
                .filter(employee -> employee.getId() == id)
                .findFirst()
                .orElseThrow(() -> new EmployeePayrollException("Employee not found with ID: " + id));
    }

    // Returns a copy of all stored employees.
    public List<Employee> getAllEmployees() {
        log.info("Fetching all employees");
        return new ArrayList<>(employees);
    }

    // Section 4 - UC3: Use the not-found exception when the update ID does not exist.
    public Employee updateEmployee(int id, Employee employee) {
        log.info("Updating employee with ID: {}", id);

        Employee existingEmployee = getEmployee(id);

        existingEmployee.setName(employee.getName());
        existingEmployee.setSalary(employee.getSalary());

        return existingEmployee;
    }

    // Section 4 - UC3: Use the not-found exception when the delete ID does not exist.
    public void deleteEmployee(int id) {
        log.info("Deleting employee with ID: {}", id);

        Employee existingEmployee = getEmployee(id);

        employees.remove(existingEmployee);
    }
}
