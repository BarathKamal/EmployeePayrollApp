package com.bridgelabz.employeepayrollapp.dto;

// sec2 - uc1: introduce dto and model
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

/** Carries employee data submitted by API clients.
 * Validates the employee name before create and update operations.
 */

// sec3 - uc1: use lombok library in dto
@Getter
@Setter
public class EmployeeRequestDTO {
    // Section 4 - UC1: Validate the employee name for create and update requests.
    @NotBlank(message = "Name is required")
    @Pattern(regexp = "^[A-Z][a-zA-Z ]{2,}$", message = "Name must start with a capital letter and contain at least 3 characters")
    private String name;

    private double salary;

    public EmployeeRequestDTO() {}

    public EmployeeRequestDTO(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
}
