package com.asher.hospitalmanagement.dto.response;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ValidationErrorResponseTest {

    @Test
    void allArgsConstructorShouldPopulateFields() {
        LocalDateTime now = LocalDateTime.now();
        Map<String, String> fieldErrors = Map.of("name", "Patient name is required");

        ValidationErrorResponse response = new ValidationErrorResponse(
                now,
                400,
                "Validation Failed",
                fieldErrors,
                "/api/patients"
        );

        assertEquals(now, response.getTimestamp());
        assertEquals(400, response.getStatus());
        assertEquals("Validation Failed", response.getError());
        assertEquals(fieldErrors, response.getFieldErrors());
        assertEquals("/api/patients", response.getPath());
    }

    @Test
    void defaultConstructorAndSettersShouldUpdateFields() {
        LocalDateTime timestamp = LocalDateTime.of(2026, 2, 10, 14, 0);
        Map<String, String> fieldErrors = Map.of("email", "Enter a valid email address");

        ValidationErrorResponse response = new ValidationErrorResponse();
        response.setTimestamp(timestamp);
        response.setStatus(400);
        response.setError("Validation Failed");
        response.setFieldErrors(fieldErrors);
        response.setPath("/api/auth/login");

        assertEquals(timestamp, response.getTimestamp());
        assertEquals(400, response.getStatus());
        assertEquals("Validation Failed", response.getError());
        assertEquals("Enter a valid email address", response.getFieldErrors().get("email"));
        assertEquals("/api/auth/login", response.getPath());
    }
}
