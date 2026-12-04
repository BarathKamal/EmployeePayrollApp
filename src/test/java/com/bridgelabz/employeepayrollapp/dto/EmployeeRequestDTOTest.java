package com.bridgelabz.employeepayrollapp.dto;

import org.junit.jupiter.api.Test;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import static org.junit.jupiter.api.Assertions.*;

/** Tests construction and accessors for employee request data.
 * Checks name constraints as well as DTO property accessors.
 */
class EmployeeRequestDTOTest {
    private final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();
    // Validates an employee name and returns its constraint violations.
    private int violationsFor(String name) { EmployeeRequestDTO dto = new EmployeeRequestDTO(name, 50000); return validator.validate(dto).size(); }
    // Verifies default values from the no-argument constructor.
    @Test void emptyDtoHasDefaultValues() { EmployeeRequestDTO dto = new EmployeeRequestDTO(); assertNull(dto.getName()); assertEquals(0.0, dto.getSalary()); }
    // Verifies a capitalized name with three letters is valid.
    @Test void acceptsValidName() { assertEquals(0, violationsFor("Asha")); }
    // Verifies a blank name is rejected.
    @Test void rejectsBlankName() { assertTrue(violationsFor("   ") > 0); }
    // Verifies a null name is rejected.
    @Test void rejectsNullName() { assertTrue(violationsFor(null) > 0); }
    // Verifies a lowercase initial is rejected.
    @Test void rejectsLowercaseInitial() { assertTrue(violationsFor("asha") > 0); }
    // Verifies a name shorter than three characters is rejected.
    @Test void rejectsNameShorterThanThreeCharacters() { assertTrue(violationsFor("Al") > 0); }
}
