package com.bridgelabz.employeepayrollapp.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Tests employee construction and property accessors.
 * Covers the identifier, name, and salary fields.
 */
class EmployeeTest {
    // Verifies an empty employee has default property values.
    @Test void emptyEmployeeHasDefaultValues() { Employee employee = new Employee(); assertNull(employee.getName()); assertEquals(0.0, employee.getSalary()); }
    // Verifies the details constructor sets the name and salary.
    @Test void detailsConstructorSetsProperties() { Employee employee = new Employee("Asha", 50000); assertEquals("Asha", employee.getName()); assertEquals(50000.0, employee.getSalary()); }
    // Verifies the identifier setter and getter.
    @Test void storesIdentifier() { Employee employee = new Employee(); employee.setId(5); assertEquals(5, employee.getId()); }
    // Verifies the name setter and getter.
    @Test void storesName() { Employee employee = new Employee(); employee.setName("Ravi"); assertEquals("Ravi", employee.getName()); }
    // Verifies the salary setter and getter.
    @Test void storesSalary() { Employee employee = new Employee(); employee.setSalary(65000.5); assertEquals(65000.5, employee.getSalary()); }
    // Verifies a null identifier reads as zero through the primitive getter.
    @Test void nullIdentifierReadsAsZero() { assertEquals(0, new Employee().getId()); }
}
