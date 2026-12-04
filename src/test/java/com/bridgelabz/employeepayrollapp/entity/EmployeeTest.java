package com.bridgelabz.employeepayrollapp.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/** Tests employee construction and property accessors.
 * Covers identifiers, names, and salary values.
 */
class EmployeeTest {

    // Verifies the no-argument constructor creates an empty employee.
    @Test
    void noArgumentConstructorCreatesEmptyEmployee() {
        Employee employee = new Employee();
        assertNull(employee.getName());
        assertEquals(0.0, employee.getSalary());
    }

    // Verifies the details constructor stores the name and salary.
    @Test
    void detailsConstructorStoresValues() {
        Employee employee = new Employee("Asha", 50000);
        assertEquals("Asha", employee.getName());
        assertEquals(50000.0, employee.getSalary());
    }

    // Verifies the identifier setter updates the identifier.
    @Test
    void setsIdentifier() {
        Employee employee = new Employee();
        employee.setId(12);
        assertEquals(12, employee.getId());
    }

    // Verifies the name setter updates the name.
    @Test
    void setsName() {
        Employee employee = new Employee();
        employee.setName("Ravi");
        assertEquals("Ravi", employee.getName());
    }

    // Verifies the salary setter updates the salary.
    @Test
    void setsSalary() {
        Employee employee = new Employee();
        employee.setSalary(72000.5);
        assertEquals(72000.5, employee.getSalary());
    }

    // Verifies that setting a null identifier is returned as zero by the primitive getter.
    @Test
    void nullIdentifierReadsAsZero() {
        assertEquals(0, new Employee().getId());
    }
}
