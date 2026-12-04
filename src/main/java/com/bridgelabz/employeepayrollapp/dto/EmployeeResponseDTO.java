package com.bridgelabz.employeepayrollapp.dto;

/** Carries employee data returned by the API.
 * Exposes the employee name and salary without persistence details.
 */

// Employee response dto
public class EmployeeResponseDTO {
    private String name;
    private double salary;

    // Creates an empty response DTO for serialization frameworks.
    public EmployeeResponseDTO() {}

    // Creates a response DTO with the supplied employee details.
    public EmployeeResponseDTO(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    // Returns the employee name.
    public String getName() {
        return name;
    }

    // Returns the employee salary.
    public double getSalary() {
        return salary;
    }
}
