package com.asher.hospitalmanagement.exception;

import com.asher.hospitalmanagement.dto.response.ApiErrorResponse;
import com.asher.hospitalmanagement.dto.response.ValidationErrorResponse;

import jakarta.validation.ConstraintViolationException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.core.MethodParameter;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpInputMessage;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.lang.reflect.Method;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

class GlobalExceptionHandlerTest {

    private GlobalExceptionHandler handler;
    private MockHttpServletRequest request;

    @BeforeEach
    void setUp() {
        handler = new GlobalExceptionHandler();
        request = new MockHttpServletRequest();
        request.setRequestURI("/api/patients/1");
    }

    @Test
    void handleResourceNotFoundShouldReturn404() {
        ResponseEntity<ApiErrorResponse> response = handler.handleResourceNotFound(
                new ResourceNotFoundException("Patient not found with ID: 1"),
                request
        );

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(404, response.getBody().getStatus());
        assertEquals("Not Found", response.getBody().getError());
        assertEquals("Patient not found with ID: 1", response.getBody().getMessage());
        assertEquals("/api/patients/1", response.getBody().getPath());
        assertNotNull(response.getBody().getTimestamp());
    }

    @Test
    void handleDuplicateResourceShouldReturn409() {
        ResponseEntity<ApiErrorResponse> response = handler.handleDuplicateResource(
                new DuplicateResourceException("Email already registered"),
                request
        );

        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(409, response.getBody().getStatus());
        assertEquals("Conflict", response.getBody().getError());
        assertEquals("Email already registered", response.getBody().getMessage());
        assertEquals("/api/patients/1", response.getBody().getPath());
    }

    @Test
    void handleMethodArgumentNotValidShouldReturn400WithFieldErrors() throws NoSuchMethodException {
        BeanPropertyBindingResult bindingResult = new BeanPropertyBindingResult(new Object(), "patientRequest");
        bindingResult.addError(new FieldError("patientRequest", "name", "Patient name is required"));
        bindingResult.addError(new FieldError("patientRequest", "age", "Age must be at least 1"));

        Method method = GlobalExceptionHandlerTest.class.getDeclaredMethod("dummyMethod", String.class);
        MethodParameter parameter = new MethodParameter(method, 0);
        MethodArgumentNotValidException exception = new MethodArgumentNotValidException(parameter, bindingResult);

        ResponseEntity<ValidationErrorResponse> response =
                handler.handleMethodArgumentNotValid(exception, request);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(400, response.getBody().getStatus());
        assertEquals("Validation Failed", response.getBody().getError());
        assertEquals("Patient name is required", response.getBody().getFieldErrors().get("name"));
        assertEquals("Age must be at least 1", response.getBody().getFieldErrors().get("age"));
        assertEquals("/api/patients/1", response.getBody().getPath());
    }

    @Test
    void handleConstraintViolationShouldReturn400() {
        ConstraintViolationException exception =
                new ConstraintViolationException("Invalid parameter", Set.of());

        ResponseEntity<ApiErrorResponse> response =
                handler.handleConstraintViolation(exception, request);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(400, response.getBody().getStatus());
        assertEquals("Invalid parameter", response.getBody().getMessage());
    }

    @Test
    void handleUnreadableMessageShouldReturn400() {
        HttpMessageNotReadableException exception =
                new HttpMessageNotReadableException("Malformed JSON", mock(HttpInputMessage.class));

        ResponseEntity<ApiErrorResponse> response =
                handler.handleUnreadableMessage(exception, request);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(400, response.getBody().getStatus());
        assertEquals("Request body is missing or contains invalid data", response.getBody().getMessage());
    }

    @Test
    void handleDataIntegrityViolationShouldReturn409() {
        DataIntegrityViolationException exception =
                new DataIntegrityViolationException("Unique constraint violation");

        ResponseEntity<ApiErrorResponse> response =
                handler.handleDataIntegrityViolation(exception, request);

        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(409, response.getBody().getStatus());
        assertEquals("The request violates a database constraint", response.getBody().getMessage());
    }

    @Test
    void handleGeneralExceptionShouldReturn500WithoutLeakingInternalMessage() {
        ResponseEntity<ApiErrorResponse> response = handler.handleGeneralException(
                new RuntimeException("Sensitive internal details"),
                request
        );

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(500, response.getBody().getStatus());
        assertEquals("An unexpected internal server error occurred", response.getBody().getMessage());
    }

    @SuppressWarnings("unused")
    private void dummyMethod(String value) {
    }
}
