package com.bridgelabz.employeepayrollapp.dto;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Tests construction and accessors for employee response data.
 * Checks the values exposed to API clients.
 */
class EmployeeResponseDTOTest {
    // Verifies default values from the no-argument constructor.
    @Test void emptyDtoHasDefaultValues() { EmployeeResponseDTO dto = new EmployeeResponseDTO(); assertNull(dto.getName()); assertEquals(0.0, dto.getSalary()); }
    // Verifies the constructor stores the supplied name.
    @Test void storesName() { assertEquals("Asha", new EmployeeResponseDTO("Asha", 50000).getName()); }
    // Verifies the constructor stores the supplied salary.
    @Test void storesSalary() { assertEquals(50000.0, new EmployeeResponseDTO("Asha", 50000).getSalary()); }
    // Verifies a zero salary is retained.
    @Test void retainsZeroSalary() { assertEquals(0.0, new EmployeeResponseDTO("Asha", 0).getSalary()); }
    // Verifies a fractional salary is retained.
    @Test void retainsFractionalSalary() { assertEquals(12.5, new EmployeeResponseDTO("Asha", 12.5).getSalary()); }
    // Verifies an empty name is retained as supplied.
    @Test void retainsEmptyName() { assertEquals("", new EmployeeResponseDTO("", 100).getName()); }
}
