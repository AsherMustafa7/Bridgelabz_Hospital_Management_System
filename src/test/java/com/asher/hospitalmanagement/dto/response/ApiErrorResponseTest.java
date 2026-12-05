package com.asher.hospitalmanagement.dto.response;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ApiErrorResponseTest {

    @Test
    void allArgsConstructorShouldPopulateFields() {
        LocalDateTime now = LocalDateTime.now();
        ApiErrorResponse response = new ApiErrorResponse(
                now,
                404,
                "Not Found",
                "Patient not found",
                "/api/patients/5"
        );

        assertEquals(now, response.getTimestamp());
        assertEquals(404, response.getStatus());
        assertEquals("Not Found", response.getError());
        assertEquals("Patient not found", response.getMessage());
        assertEquals("/api/patients/5", response.getPath());
    }

    @Test
    void defaultConstructorAndSettersShouldUpdateFields() {
        LocalDateTime timestamp = LocalDateTime.of(2026, 1, 15, 10, 30);
        ApiErrorResponse response = new ApiErrorResponse();
        response.setTimestamp(timestamp);
        response.setStatus(409);
        response.setError("Conflict");
        response.setMessage("Duplicate email");
        response.setPath("/api/auth/register");

        assertEquals(timestamp, response.getTimestamp());
        assertEquals(409, response.getStatus());
        assertEquals("Conflict", response.getError());
        assertEquals("Duplicate email", response.getMessage());
        assertEquals("/api/auth/register", response.getPath());
    }
}
