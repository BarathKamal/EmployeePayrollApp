package com.bridgelabz.employeepayrollapp.entity;

/** Represents an employee and its payroll details.
 * Stores the identifier, name, and salary used by the application.
 */
public class Employee {

    private Integer id; // for holding null
    private String name;
    private double salary;

    // Creates an empty employee for frameworks and data binding.
    public Employee() {}

    // Creates an employee with a name and salary.
    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    // Returns the employee identifier.
    public int getId() {
        return id;
    }

    // Updates the employee identifier.
    public void setId(int id) {
        this.id = id;
    }
    // Returns the employee name.
    public String getName() {
        return name;
    }

    // Updates the employee name.
    public void setName(String name) {
        this.name = name;
    }

    // Returns the employee salary.
    public double getSalary() {
        return salary;
    }

    // Updates the employee salary.
    public void setSalary(double salary) {
        this.salary = salary;
    }
}
