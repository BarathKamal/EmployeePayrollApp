package com.bridgelabz.employeepayrollapp.mapper;

import com.bridgelabz.employeepayrollapp.dto.EmployeeRequestDTO;
import com.bridgelabz.employeepayrollapp.dto.EmployeeResponseDTO;
import com.bridgelabz.employeepayrollapp.entity.Employee;
import org.springframework.stereotype.Component;

/** Converts between employee DTOs and the employee model.
 * Keeps API request and response mapping in one component.
 */
@Component
public class EmployeeMapper {

    // Converts an API request into an employee model.
    public Employee toEmployee(EmployeeRequestDTO employeeRequestDTO) {
        return new Employee(employeeRequestDTO.getName(), employeeRequestDTO.getSalary());
    }

    // Converts an employee model into an API response DTO.
    public EmployeeResponseDTO toEmployeeResponseDTO(Employee employee) {
        return new EmployeeResponseDTO(employee.getName(), employee.getSalary());
    }
}
