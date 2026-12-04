package com.bridgelabz.employeepayrollapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Starts the Employee Payroll Spring Boot application.
 * Enables component scanning and Spring Boot auto-configuration for the project.
 */
@SpringBootApplication
public class EmployeePayrollAppApplication {

	// Launches the application with the supplied command-line arguments.
	public static void main(String[] args) {
		SpringApplication.run(EmployeePayrollAppApplication.class, args);
	}

}
