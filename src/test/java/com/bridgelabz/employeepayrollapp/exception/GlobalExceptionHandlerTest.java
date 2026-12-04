package com.bridgelabz.employeepayrollapp.exception;

import com.bridgelabz.employeepayrollapp.dto.EmployeeRequestDTO;
import org.junit.jupiter.api.Test;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/** Tests API error responses for validation and missing employees.
 * Checks client-readable status, field details, and exception messages.
 */
class GlobalExceptionHandlerTest {
    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    // Builds a validation exception containing one field error.
    private MethodArgumentNotValidException validationException(String field, String message) throws Exception {
        Method method = getClass().getDeclaredMethod("sampleRequest", EmployeeRequestDTO.class);
        MethodParameter parameter = new MethodParameter(method, 0);
        BeanPropertyBindingResult bindingResult = new BeanPropertyBindingResult(new EmployeeRequestDTO(), "employeeRequestDTO");
        bindingResult.addError(new FieldError("employeeRequestDTO", field, null, false, null, null, message));
        return new MethodArgumentNotValidException(parameter, bindingResult);
    }

    // Provides a parameter signature for validation exception metadata.
    private void sampleRequest(EmployeeRequestDTO request) {}

    // Verifies validation failures return HTTP 400.
    @Test
    void returnsBadRequestStatus() throws Exception {
        ResponseEntity<Map<String, Object>> response = handler.handleValidationErrors(validationException("name", "Name is required"));
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }

    // Verifies the payload labels the error as validation failure.
    @Test
    void includesValidationErrorLabel() throws Exception {
        assertEquals("Validation failed", handler.handleValidationErrors(validationException("name", "Name is required")).getBody().get("error"));
    }

    // Verifies the payload includes a field error list.
    @Test
    void includesFieldErrorList() throws Exception {
        Object fieldErrors = handler.handleValidationErrors(validationException("name", "Name is required")).getBody().get("fieldErrors");
        assertInstanceOf(List.class, fieldErrors);
        assertEquals(1, ((List<?>) fieldErrors).size());
    }

    // Verifies field error details expose the field and message.
    @Test
    void includesFieldAndMessage() throws Exception {
        Map<String, Object> body = handler.handleValidationErrors(validationException("name", "Name is required")).getBody();
        Map<?, ?> error = (Map<?, ?>) ((List<?>) body.get("fieldErrors")).get(0);
        assertEquals("name", error.get("field"));
        assertEquals("Name is required", error.get("message"));
    }

    // Verifies employee lookup exceptions return HTTP 404.
    @Test
    void notFoundExceptionReturnsNotFoundStatus() {
        assertEquals(HttpStatus.NOT_FOUND, handler.handleEmployeePayrollException(new EmployeePayrollException("missing")).getStatusCode());
    }

    // Verifies employee lookup exceptions include a friendly error and message.
    @Test
    void notFoundExceptionIncludesErrorAndMessage() {
        Map<String, Object> body = handler.handleEmployeePayrollException(new EmployeePayrollException("Employee not found with ID: 9")).getBody();
        assertEquals("Employee not found", body.get("error"));
        assertEquals("Employee not found with ID: 9", body.get("message"));
    }
}
