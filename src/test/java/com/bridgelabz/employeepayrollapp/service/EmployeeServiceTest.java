package com.bridgelabz.employeepayrollapp.service;

import com.bridgelabz.employeepayrollapp.entity.Employee;
import com.bridgelabz.employeepayrollapp.exception.EmployeePayrollException;
import com.bridgelabz.employeepayrollapp.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/** Tests employee service operations backed by the repository.
 * Verifies persistence calls and not-found handling.
 */
class EmployeeServiceTest {
    private EmployeeRepository repository;
    private EmployeeService service;
    // Creates a mocked repository and service before each test.
    @BeforeEach void setUp() { repository = mock(EmployeeRepository.class); service = new EmployeeService(repository); }
    // Verifies creating an employee saves and returns the persisted instance.
    @Test void savesEmployeeOnCreate() { Employee employee = new Employee("Asha", 50000); when(repository.save(employee)).thenReturn(employee); assertSame(employee, service.addEmployee(employee)); verify(repository).save(employee); }
    // Verifies lookup returns the employee stored under its ID.
    @Test void returnsEmployeeWhenFound() { Employee employee = new Employee("Asha", 50000); when(repository.findById(4)).thenReturn(Optional.of(employee)); assertSame(employee, service.getEmployee(4)); }
    // Verifies lookup throws the payroll exception when the ID is missing.
    @Test void throwsWhenEmployeeIsMissing() { when(repository.findById(4)).thenReturn(Optional.empty()); assertThrows(EmployeePayrollException.class, () -> service.getEmployee(4)); }
    // Verifies listing delegates to the repository.
    @Test void returnsAllEmployees() { List<Employee> employees = List.of(new Employee("Asha", 50000)); when(repository.findAll()).thenReturn(employees); assertSame(employees, service.getAllEmployees()); }
    // Verifies updates save the changed employee.
    @Test void savesUpdatedEmployee() { Employee existing = new Employee("Asha", 50000); when(repository.findById(4)).thenReturn(Optional.of(existing)); when(repository.save(existing)).thenReturn(existing); Employee result = service.updateEmployee(4, new Employee("Ravi", 60000)); assertEquals("Ravi", result.getName()); assertEquals(60000.0, result.getSalary()); verify(repository).save(existing); }
    // Verifies deletion delegates the existing employee to the repository.
    @Test void deletesExistingEmployee() { Employee existing = new Employee("Asha", 50000); when(repository.findById(4)).thenReturn(Optional.of(existing)); service.deleteEmployee(4); verify(repository).delete(existing); }
}
