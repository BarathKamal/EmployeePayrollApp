package com.bridgelabz.employeepayrollapp.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Tests construction and inheritance of employee lookup exceptions.
 * Ensures client-readable messages are retained.
 */
class EmployeePayrollExceptionTest {
    // Verifies the exception retains its message.
    @Test void retainsMessage() { assertEquals("Employee not found with ID: 5", new EmployeePayrollException("Employee not found with ID: 5").getMessage()); }
    // Verifies an empty message is retained.
    @Test void retainsEmptyMessage() { assertEquals("", new EmployeePayrollException("").getMessage()); }
    // Verifies a null message remains null.
    @Test void retainsNullMessage() { assertNull(new EmployeePayrollException(null).getMessage()); }
    // Verifies the exception is a runtime exception.
    @Test void extendsRuntimeException() { assertTrue(new EmployeePayrollException("missing") instanceof RuntimeException); }
    // Verifies it can be thrown and caught by its own type.
    @Test void canBeCaughtAsEmployeePayrollException() { assertThrows(EmployeePayrollException.class, () -> { throw new EmployeePayrollException("missing"); }); }
    // Verifies its runtime type is the employee payroll exception.
    @Test void hasExpectedRuntimeType() { assertEquals(EmployeePayrollException.class, new EmployeePayrollException("missing").getClass()); }
}
