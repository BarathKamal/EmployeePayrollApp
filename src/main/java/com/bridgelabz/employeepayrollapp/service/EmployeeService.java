
package com.bridgelabz.employeepayrollapp.service;

import com.bridgelabz.employeepayrollapp.entity.Employee;
import com.bridgelabz.employeepayrollapp.exception.EmployeePayrollException;
import com.bridgelabz.employeepayrollapp.repository.EmployeeRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

// sec2 - uc2: introduce services layer
// sec2 - uc3: ability for the services layer to store data
@Slf4j // sec3 - uc2: use lombok library for logging
@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // Add employee
    public Employee addEmployee(Employee employee) {
        log.info("Creating employee");

        employee = employeeRepository.save(employee);

        log.info("Employee created successfully with ID: " + employee.getId());
        return employee;
    }

    // Section 4 - UC3: Get an employee or throw a user-friendly not-found exception.
    public Employee getEmployee(int id) {
        log.debug("Fetching employee with ID: " + id);
        return employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeePayrollException("Employee not found with ID: " + id));
    }

    // Get all employees
    public List<Employee> getAllEmployees() {
        log.info("Fetching all employees");
        return employeeRepository.findAll();
    }

    // Section 4 - UC3: Use the not-found exception when the update ID does not exist.
    public Employee updateEmployee(int id, Employee employee) {
        log.info("Updating employee with ID: {}", id);

        Employee existingEmployee = getEmployee(id);

        existingEmployee.setName(employee.getName());
        existingEmployee.setSalary(employee.getSalary());

        return employeeRepository.save(existingEmployee);
    }

    // Section 4 - UC3: Use the not-found exception when the delete ID does not exist.
    public void deleteEmployee(int id) {
        log.info("Deleting employee with ID: {}", id);

        Employee existingEmployee = getEmployee(id);

        employeeRepository.delete(existingEmployee);
    }
}
