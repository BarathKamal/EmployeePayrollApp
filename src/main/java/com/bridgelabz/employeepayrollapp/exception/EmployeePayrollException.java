package com.bridgelabz.employeepayrollapp.exception;

// Section 4 - UC3: Represent a requested employee ID that does not exist.
/** Represents an employee lookup failure for the payroll service.
 * Carries a client-readable message for the global exception handler.
 */
public class EmployeePayrollException extends RuntimeException {

    // Creates a not-found exception with a client-readable message.
    public EmployeePayrollException(String message) {
        super(message);
    }
}
