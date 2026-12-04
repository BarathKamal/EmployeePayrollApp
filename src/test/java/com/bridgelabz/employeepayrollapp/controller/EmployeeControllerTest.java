package com.bridgelabz.employeepayrollapp.controller;

import com.bridgelabz.employeepayrollapp.dto.EmployeeRequestDTO;
import com.bridgelabz.employeepayrollapp.dto.EmployeeResponseDTO;
import com.bridgelabz.employeepayrollapp.entity.Employee;
import com.bridgelabz.employeepayrollapp.exception.EmployeePayrollException;
import com.bridgelabz.employeepayrollapp.mapper.EmployeeMapper;
import com.bridgelabz.employeepayrollapp.service.EmployeeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/** Tests HTTP controller responses using a mocked employee service.
 * Covers CRUD success cases and missing employee handling.
 */
class EmployeeControllerTest {
    private EmployeeService service;
    private EmployeeController controller;
    // Creates a fresh controller with mocked service and concrete mapper.
    @BeforeEach void setUp() { service = mock(EmployeeService.class); controller = new EmployeeController(service); controller.mapper = new EmployeeMapper(); }
    // Verifies an empty collection returns no content.
    @Test void emptyListReturnsNoContent() { when(service.getAllEmployees()).thenReturn(List.of()); assertEquals(HttpStatus.NO_CONTENT, controller.getAllEmployees().getStatusCode()); }
    // Verifies creating an employee returns created status and details.
    @Test void createReturnsCreatedEmployee() { Employee saved = new Employee("Asha", 50000); when(service.addEmployee(any(Employee.class))).thenReturn(saved); ResponseEntity<EmployeeResponseDTO> response = controller.createEmployee(new EmployeeRequestDTO("Asha", 50000)); assertEquals(HttpStatus.CREATED, response.getStatusCode()); assertEquals("Asha", response.getBody().getName()); }
    // Verifies the collection endpoint maps employees to response DTOs.
    @Test void listReturnsMappedEmployees() { when(service.getAllEmployees()).thenReturn(List.of(new Employee("Asha", 50000))); ResponseEntity<List<EmployeeResponseDTO>> response = controller.getAllEmployees(); assertEquals(HttpStatus.OK, response.getStatusCode()); assertEquals("Asha", response.getBody().get(0).getName()); }
    // Verifies lookup returns a response for an existing employee.
    @Test void lookupReturnsExistingEmployee() { when(service.getEmployee(1)).thenReturn(new Employee("Asha", 50000)); assertEquals("Asha", controller.getEmployeeById(1).getBody().getName()); }
    // Verifies lookup propagates the not-found exception for global handling.
    @Test void lookupPropagatesMissingEmployee() { when(service.getEmployee(99)).thenThrow(new EmployeePayrollException("missing")); assertThrows(EmployeePayrollException.class, () -> controller.getEmployeeById(99)); }
    // Verifies updates return the changed employee representation.
    @Test void updateReturnsUpdatedEmployee() { when(service.updateEmployee(eq(1), any(Employee.class))).thenReturn(new Employee("Ravi", 60000)); ResponseEntity<EmployeeResponseDTO> response = controller.updateEmployee(1, new EmployeeRequestDTO("Ravi", 60000)); assertEquals(HttpStatus.OK, response.getStatusCode()); assertEquals("Ravi", response.getBody().getName()); }
    // Verifies deletion returns no content after delegating to the service.
    @Test void deleteReturnsNoContent() { ResponseEntity<Void> response = controller.deleteEmployee(1); assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode()); verify(service).deleteEmployee(1); }
}
