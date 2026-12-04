package com.bridgelabz.employeepayrollapp.dto;

/** Carries employee data returned by the API.
 * Exposes employee name and salary without persistence details.
 */

import lombok.Getter;
import lombok.Setter;

// Employee response DTO with Lombok-generated accessors.
@Getter
@Setter
public class EmployeeResponseDTO {
    private String name;
    private double salary;

    public EmployeeResponseDTO() {}

    public EmployeeResponseDTO(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
}
