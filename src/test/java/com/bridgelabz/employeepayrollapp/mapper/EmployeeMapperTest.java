package com.bridgelabz.employeepayrollapp.mapper;

import com.bridgelabz.employeepayrollapp.dto.EmployeeRequestDTO;
import com.bridgelabz.employeepayrollapp.dto.EmployeeResponseDTO;
import com.bridgelabz.employeepayrollapp.entity.Employee;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/** Tests conversion between employee models and API DTOs.
 * Ensures names and salaries survive each mapping direction.
 */
class EmployeeMapperTest {
    private final EmployeeMapper mapper = new EmployeeMapper();

    // Verifies request mapping creates an employee with the request name.
    @Test
    void mapsRequestNameToEmployee() {
        assertEquals("Asha", mapper.toEmployee(new EmployeeRequestDTO("Asha", 50000)).getName());
    }

    // Verifies request mapping creates an employee with the request salary.
    @Test
    void mapsRequestSalaryToEmployee() {
        assertEquals(50000.0, mapper.toEmployee(new EmployeeRequestDTO("Asha", 50000)).getSalary());
    }

    // Verifies request mapping does not assign an identifier.
    @Test
    void requestMappingLeavesIdentifierUnset() {
        assertEquals(0, mapper.toEmployee(new EmployeeRequestDTO("Asha", 50000)).getId());
    }

    // Verifies response mapping copies the employee name.
    @Test
    void mapsEmployeeNameToResponse() {
        assertEquals("Asha", mapper.toEmployeeResponseDTO(new Employee("Asha", 50000)).getName());
    }

    // Verifies response mapping copies the employee salary.
    @Test
    void mapsEmployeeSalaryToResponse() {
        assertEquals(50000.0, mapper.toEmployeeResponseDTO(new Employee("Asha", 50000)).getSalary());
    }

    // Verifies response mapping omits the employee identifier.
    @Test
    void responseMappingDoesNotExposeIdentifier() {
        Employee employee = new Employee("Asha", 50000);
        employee.setId(7);
        EmployeeResponseDTO response = mapper.toEmployeeResponseDTO(employee);
        assertEquals("Asha", response.getName());
        assertEquals(50000.0, response.getSalary());
    }
}
