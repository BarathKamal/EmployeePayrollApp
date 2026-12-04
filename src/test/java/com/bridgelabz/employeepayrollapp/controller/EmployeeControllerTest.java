package com.bridgelabz.employeepayrollapp.controller;

import com.bridgelabz.employeepayrollapp.dto.EmployeeRequestDTO;
import com.bridgelabz.employeepayrollapp.dto.EmployeeResponseDTO;
import com.bridgelabz.employeepayrollapp.mapper.EmployeeMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/** Tests direct employee controller operations and HTTP results.
 * Covers empty, successful, and missing-record responses.
 */
class EmployeeControllerTest {
    private EmployeeController controller;

    // Creates a fresh controller and mapper before each test.
    @BeforeEach
    void setUp() {
        controller = new EmployeeController(new EmployeeMapper());
    }

    // Verifies an empty collection returns no content.
    @Test
    void getAllEmployeesReturnsNoContentWhenEmpty() {
        assertEquals(HttpStatus.NO_CONTENT, controller.getAllEmployees().getStatusCode());
    }

    // Verifies creating an employee returns created status and mapped details.
    @Test
    void createEmployeeReturnsCreatedEmployee() {
        ResponseEntity<EmployeeResponseDTO> response = controller.createEmployee(new EmployeeRequestDTO("Asha", 50000));
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals("Asha", response.getBody().getName());
    }

    // Verifies the collection endpoint returns created employees.
    @Test
    void getAllEmployeesReturnsStoredEmployees() {
        controller.createEmployee(new EmployeeRequestDTO("Asha", 50000));
        ResponseEntity<List<EmployeeResponseDTO>> response = controller.getAllEmployees();
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().size());
    }

    // Verifies lookup returns an employee with matching details.
    @Test
    void getEmployeeByIdReturnsMatchingEmployee() {
        controller.createEmployee(new EmployeeRequestDTO("Asha", 50000));
        ResponseEntity<EmployeeResponseDTO> response = controller.getEmployeeById(1);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Asha", response.getBody().getName());
    }

    // Verifies lookup for an unknown identifier returns not found.
    @Test
    void getEmployeeByIdReturnsNotFoundWhenMissing() {
        assertEquals(HttpStatus.NOT_FOUND, controller.getEmployeeById(99).getStatusCode());
    }

    // Verifies updating an employee returns its changed details.
    @Test
    void updateEmployeeChangesStoredDetails() {
        controller.createEmployee(new EmployeeRequestDTO("Asha", 50000));
        ResponseEntity<EmployeeResponseDTO> response = controller.updateEmployee(1, new EmployeeRequestDTO("Ravi", 60000));
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Ravi", controller.getEmployeeById(1).getBody().getName());
    }

    // Verifies deleting an employee removes it and returns no content.
    @Test
    void deleteEmployeeRemovesStoredEmployee() {
        controller.createEmployee(new EmployeeRequestDTO("Asha", 50000));
        assertEquals(HttpStatus.NO_CONTENT, controller.deleteEmployee(1).getStatusCode());
        assertEquals(HttpStatus.NO_CONTENT, controller.getAllEmployees().getStatusCode());
    }
}
