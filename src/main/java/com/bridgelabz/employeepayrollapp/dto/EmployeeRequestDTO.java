package com.bridgelabz.employeepayrollapp.dto;

/** Carries employee data submitted by API clients.
 * Exposes the requested employee name and salary values.
 */

// Employee request dto
public class EmployeeRequestDTO {
    private String name;

    private double salary;

    // Creates an empty request DTO for serialization frameworks.
    public EmployeeRequestDTO() {}

    // Creates a request DTO with the supplied employee details.
    public EmployeeRequestDTO(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    // Returns the requested employee name.
    public String getName() {
        return name;
    }

    // Returns the requested employee salary.
    public double getSalary() {
        return salary;
    }
}
