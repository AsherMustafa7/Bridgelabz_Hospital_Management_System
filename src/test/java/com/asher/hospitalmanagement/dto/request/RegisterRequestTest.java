package com.asher.hospitalmanagement.dto.request;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class RegisterRequestTest {

    private static ValidatorFactory validatorFactory;
    private static Validator validator;

    @BeforeAll
    static void initValidator() {
        validatorFactory = Validation.buildDefaultValidatorFactory();
        validator = validatorFactory.getValidator();
    }

    @AfterAll
    static void closeValidator() {
        validatorFactory.close();
    }

    @Test
    void validRegisterRequestShouldPassValidation() {
        RegisterRequest request = new RegisterRequest("Asher", "asher@example.com", "Password@123");

        Set<ConstraintViolation<RegisterRequest>> violations = validator.validate(request);

        assertTrue(violations.isEmpty());
        assertEquals("Asher", request.getName());
        assertEquals("asher@example.com", request.getEmail());
        assertEquals("Password@123", request.getPassword());
    }

    @Test
    void defaultConstructorAndSettersShouldUpdateFields() {
        RegisterRequest request = new RegisterRequest();
        request.setName("Dr. Smith");
        request.setEmail("smith@hospital.com");
        request.setPassword("SecurePass123");

        assertEquals("Dr. Smith", request.getName());
        assertEquals("smith@hospital.com", request.getEmail());
        assertEquals("SecurePass123", request.getPassword());
        assertTrue(validator.validate(request).isEmpty());
    }

    @Test
    void invalidFieldsShouldTriggerValidationViolations() {
        RegisterRequest request = new RegisterRequest("", "bad-email", "12345");

        Set<ConstraintViolation<RegisterRequest>> violations = validator.validate(request);

        assertEquals(3, violations.size());
    }
}
