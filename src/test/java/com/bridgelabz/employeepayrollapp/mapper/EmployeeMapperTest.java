package com.bridgelabz.employeepayrollapp.mapper;

import com.bridgelabz.employeepayrollapp.dto.*;
import com.bridgelabz.employeepayrollapp.entity.Employee;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Tests conversion between employee models and API DTOs.
 * Ensures names and salaries are copied in both directions.
 */
class EmployeeMapperTest {
    private final EmployeeMapper mapper = new EmployeeMapper();
    // Verifies request mapping copies the name.
    @Test void requestMappingCopiesName() { assertEquals("Asha", mapper.toEmployee(new EmployeeRequestDTO("Asha", 50000)).getName()); }
    // Verifies request mapping copies the salary.
    @Test void requestMappingCopiesSalary() { assertEquals(50000.0, mapper.toEmployee(new EmployeeRequestDTO("Asha", 50000)).getSalary()); }
    // Verifies request mapping leaves the ID unset.
    @Test void requestMappingLeavesIdUnset() { assertEquals(0, mapper.toEmployee(new EmployeeRequestDTO("Asha", 50000)).getId()); }
    // Verifies response mapping copies the employee name.
    @Test void responseMappingCopiesName() { assertEquals("Asha", mapper.toEmployeeResponseDTO(new Employee("Asha", 50000)).getName()); }
    // Verifies response mapping copies the employee salary.
    @Test void responseMappingCopiesSalary() { assertEquals(50000.0, mapper.toEmployeeResponseDTO(new Employee("Asha", 50000)).getSalary()); }
    // Verifies response mapping produces a non-null DTO.
    @Test void responseMappingReturnsDto() { assertNotNull(mapper.toEmployeeResponseDTO(new Employee("Asha", 50000))); }
}
