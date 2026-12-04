package com.bridgelabz.employeepayrollapp.controller;

import com.bridgelabz.employeepayrollapp.dto.EmployeeRequestDTO;
import com.bridgelabz.employeepayrollapp.dto.EmployeeResponseDTO;
import com.bridgelabz.employeepayrollapp.mapper.EmployeeMapper;
import com.bridgelabz.employeepayrollapp.service.EmployeeService;
import com.bridgelabz.employeepayrollapp.exception.EmployeePayrollException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/** Tests direct employee controller operations and HTTP responses.
 * Covers successful requests and missing employee lookups.
 */
class EmployeeControllerTest {
    private EmployeeController controller;
    // Creates a fresh controller before each test.
    @BeforeEach void setUp() { controller = new EmployeeController(new EmployeeService()); controller.mapper = new EmployeeMapper(); }
    // Verifies an empty collection returns no content.
    @Test void emptyListReturnsNoContent() { assertEquals(HttpStatus.NO_CONTENT, controller.getAllEmployees().getStatusCode()); }
    // Verifies creating an employee returns created status and details.
    @Test void createReturnsCreatedEmployee() { ResponseEntity<EmployeeResponseDTO> response = controller.createEmployee(new EmployeeRequestDTO("Asha", 50000)); assertEquals(HttpStatus.CREATED, response.getStatusCode()); assertEquals("Asha", response.getBody().getName()); }
    // Verifies the list endpoint returns previously created employees.
    @Test void listReturnsCreatedEmployee() { controller.createEmployee(new EmployeeRequestDTO("Asha", 50000)); ResponseEntity<List<EmployeeResponseDTO>> response = controller.getAllEmployees(); assertEquals(HttpStatus.OK, response.getStatusCode()); assertEquals(1, response.getBody().size()); }
    // Verifies lookup returns the matching employee.
    @Test void lookupReturnsExistingEmployee() { controller.createEmployee(new EmployeeRequestDTO("Asha", 50000)); assertEquals("Asha", controller.getEmployeeById(1).getBody().getName()); }
    // Verifies lookup of an unknown employee returns not found.
    @Test void lookupThrowsForMissingEmployee() { assertThrows(EmployeePayrollException.class, () -> controller.getEmployeeById(99)); }
    // Verifies updating changes the stored employee details.
    @Test void updateChangesEmployeeDetails() { controller.createEmployee(new EmployeeRequestDTO("Asha", 50000)); controller.updateEmployee(1, new EmployeeRequestDTO("Ravi", 60000)); assertEquals("Ravi", controller.getEmployeeById(1).getBody().getName()); }
    // Verifies deleting removes the employee and returns no content.
    @Test void deleteRemovesEmployee() { controller.createEmployee(new EmployeeRequestDTO("Asha", 50000)); assertEquals(HttpStatus.NO_CONTENT, controller.deleteEmployee(1).getStatusCode()); assertEquals(HttpStatus.NO_CONTENT, controller.getAllEmployees().getStatusCode()); }
}
