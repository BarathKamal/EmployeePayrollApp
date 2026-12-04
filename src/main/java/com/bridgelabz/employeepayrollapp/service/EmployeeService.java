
package com.bridgelabz.employeepayrollapp.service;

import com.bridgelabz.employeepayrollapp.entity.Employee;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** Stores employee records and provides payroll operations.
 * Manages IDs and in-memory employee data for this use case.
 */
@Service
public class EmployeeService {

    // In-memory storage
    private final List<Employee> employees = new ArrayList<>();

    // Manual ID generation
    private int nextId = 1;

    // Adds an employee and assigns its next ID.
    public Employee addEmployee(Employee employee) {
        employee.setId(nextId++);
        employees.add(employee);
        return employee;
    }

    // Looks up an employee by its ID.
    public Optional<Employee> getEmployee(int id) {
        return employees.stream()
                .filter(employee -> employee.getId() == id)
                .findFirst();
    }

    // Returns a copy of all stored employees.
    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees);
    }

    // Updates the name and salary of an existing employee.
    public Employee updateEmployee(int id, Employee employee) {

        Employee existingEmployee = getEmployee(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found: " + id));

        existingEmployee.setName(employee.getName());
        existingEmployee.setSalary(employee.getSalary());

        return existingEmployee;
    }

    // Deletes the employee with the requested ID.
    public void deleteEmployee(int id) {

        Employee existingEmployee = getEmployee(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found: " + id));

        employees.remove(existingEmployee);
    }
}
