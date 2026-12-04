package com.bridgelabz.employeepayrollapp.dto;

/** Carries employee data submitted by API clients.
 * Exposes the requested employee name and salary values.
 */
import lombok.Getter;
import lombok.Setter;

// Employee request DTO with Lombok-generated accessors.

// sec3 - uc1: use lombok library in dto
@Getter
@Setter
public class EmployeeRequestDTO {
    private String name;

    private double salary;

    public EmployeeRequestDTO() {}

    public EmployeeRequestDTO(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
}
