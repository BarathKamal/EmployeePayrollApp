
package com.bridgelabz.employeepayrollapp.service;

import com.bridgelabz.employeepayrollapp.entity.Employee;
import com.bridgelabz.employeepayrollapp.exception.EmployeePayrollException;
import com.bridgelabz.employeepayrollapp.repository.EmployeeRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/** Stores employee records and provides payroll operations.
 * Delegates persistence to the employee JPA repository.
 */
@Slf4j // sec3 - uc2: use lombok library for logging
@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // Adds an employee through the repository.
    public Employee addEmployee(Employee employee) {
        log.info("Creating employee");

        employee = employeeRepository.save(employee);

        log.info("Employee created successfully with ID: " + employee.getId());
        return employee;
    }

    // Returns an employee or throws a user-friendly not-found exception.
    public Employee getEmployee(int id) {
        log.debug("Fetching employee with ID: " + id);
        return employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeePayrollException("Employee not found with ID: " + id));
    }

    // Returns all employees persisted in the repository.
    public List<Employee> getAllEmployees() {
        log.info("Fetching all employees");
        return employeeRepository.findAll();
    }

    // Updates an existing employee and saves the changed record.
    public Employee updateEmployee(int id, Employee employee) {
        log.info("Updating employee with ID: {}", id);

        Employee existingEmployee = getEmployee(id);

        existingEmployee.setName(employee.getName());
        existingEmployee.setSalary(employee.getSalary());

        return employeeRepository.save(existingEmployee);
    }

    // Deletes an existing employee from the repository.
    public void deleteEmployee(int id) {
        log.info("Deleting employee with ID: {}", id);

        Employee existingEmployee = getEmployee(id);

        employeeRepository.delete(existingEmployee);
    }
}
