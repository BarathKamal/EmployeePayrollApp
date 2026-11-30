## Employee Payroll App

#### Description

The Employee Payroll App is a Spring Boot REST API application that performs CRUD operations to manage employee records, including names and salaries.
It uses Spring Data JPA and MySQL for database connectivity and persistent storage, following a layered architecture with Controller, Service, and Repository.

### Section 1: Employee Payroll App Setup

#### Use Case 1: Create Employee Payroll Spring Project
Create a Spring Boot project to handle REST requests and test APIs

#### Use Case 2: Create REST Controller
Create a REST Controller to demonstrate HTTP methods and establish REST API connectivity with MySQL.

### Section 2: Handling Employee Payroll DTO and Model in Employee Payroll Service Layer

#### Use Case 1: Introduce DTO and Model
Introduce DTO and Model classes with employee name and salary fields to transfer and manage employee data.

#### Use Case 2: Introduce Services Layer
Introduce a Service layer to manage employee data and implement dependency injection between the Controller and Service.

#### Use Case 3: Store Employee Payroll Data
Enable the Service layer to store, retrieve, update, and delete employee payroll data using an in-memory List.

### Section 3: Application Settings

#### Use Case 1: Use Lombok Library in DTO
Integrate Lombok to automatically generate getters and setters for DTO classes.

#### Use Case 2: Use Lombok for Logging
Integrate Lombok's @Slf4j annotation to enable logging within application classes.

#### Use Case 3: Configure Logging Profiles
Configure logging levels, output destinations, and patterns separately for development, staging, and production environments.

#### Use Case 4: Database Settings as Environment Variables
Read the MySQL connection URL, username, and password from the `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` environment variables. Set these variables in the environment where the application runs before starting the app. Do not add database credentials to the properties files or commit them to Git.

### Section 4: Data Validation and Exception Handling

#### Use Case 1: Add Validation to Name Field
Require a non-blank employee name and validate its pattern for both create and update requests. Names must start with a capital letter and contain at least three characters using letters and spaces.

#### Use Case 2: Provide User Friendly Error Response in Case Validation Fails
Handle request validation failures through a global `@ControllerAdvice` handler and return HTTP 400 with field-level error messages.

#### Use Case 3: Throw User Friendly Errors if Employee ID Is Not Found
Use a custom `EmployeePayrollException` and global exception handler to return HTTP 404 with a clear message when an employee ID is missing during read, update, or delete requests.
