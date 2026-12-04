package com.bridgelabz.employeepayrollapp.service;

import org.junit.jupiter.api.Test;
import com.bridgelabz.employeepayrollapp.entity.Employee;
import static org.junit.jupiter.api.Assertions.*;

/** Tests the employee service business operations.
 * Covers create, lookup, list, update, and delete operations.
 */
class EmployeeServiceTest {
    private final EmployeeService service = new EmployeeService();
    // Verifies creating an employee assigns an ID and stores the employee.
    @Test void addsEmployee() { Employee employee = service.addEmployee(new Employee("Asha", 50000)); assertEquals(1, employee.getId()); assertEquals(1, service.getAllEmployees().size()); }
    // Verifies an existing employee can be retrieved by ID.
    @Test void getsEmployeeById() { service.addEmployee(new Employee("Asha", 50000)); assertEquals("Asha", service.getEmployee(1).getName()); }
    // Verifies lookup throws a payroll exception for an unknown ID.
    @Test void throwsForMissingEmployee() { assertThrows(com.bridgelabz.employeepayrollapp.exception.EmployeePayrollException.class, () -> service.getEmployee(99)); }
    // Verifies listing returns all stored employees.
    @Test void listsAllEmployees() { service.addEmployee(new Employee("Asha", 50000)); service.addEmployee(new Employee("Ravi", 60000)); assertEquals(2, service.getAllEmployees().size()); }
    // Verifies updating changes the stored employee properties.
    @Test void updatesEmployee() { service.addEmployee(new Employee("Asha", 50000)); Employee updated = service.updateEmployee(1, new Employee("Ravi", 60000)); assertEquals("Ravi", updated.getName()); assertEquals(60000.0, updated.getSalary()); }
    // Verifies deleting removes the employee from the service.
    @Test void deletesEmployee() { service.addEmployee(new Employee("Asha", 50000)); service.deleteEmployee(1); assertTrue(service.getAllEmployees().isEmpty()); }
}
