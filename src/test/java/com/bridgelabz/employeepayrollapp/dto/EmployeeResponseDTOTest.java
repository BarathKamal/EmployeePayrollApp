package com.bridgelabz.employeepayrollapp.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/** Tests construction and accessors for employee response data.
 * Checks the values exposed to API clients.
 */
class EmployeeResponseDTOTest {

    // Verifies the no-argument constructor initializes default values.
    @Test
    void noArgumentConstructorCreatesEmptyDto() {
        EmployeeResponseDTO dto = new EmployeeResponseDTO();
        assertNull(dto.getName());
        assertEquals(0.0, dto.getSalary());
    }

    // Verifies the full constructor stores the employee name.
    @Test
    void constructorStoresName() {
        assertEquals("Asha", new EmployeeResponseDTO("Asha", 50000).getName());
    }

    // Verifies the full constructor stores the employee salary.
    @Test
    void constructorStoresSalary() {
        assertEquals(50000.0, new EmployeeResponseDTO("Asha", 50000).getSalary());
    }

    // Verifies a zero salary is retained.
    @Test
    void acceptsZeroSalary() {
        assertEquals(0.0, new EmployeeResponseDTO("Asha", 0).getSalary());
    }

    // Verifies a fractional salary is retained.
    @Test
    void acceptsFractionalSalary() {
        assertEquals(1250.75, new EmployeeResponseDTO("Asha", 1250.75).getSalary());
    }

    // Verifies an empty name is retained as supplied.
    @Test
    void acceptsEmptyName() {
        assertEquals("", new EmployeeResponseDTO("", 100).getName());
    }
}
