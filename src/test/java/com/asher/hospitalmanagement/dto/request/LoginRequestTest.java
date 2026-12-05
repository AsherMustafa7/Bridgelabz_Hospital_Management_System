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

class LoginRequestTest {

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
    void validLoginRequestShouldPassValidation() {
        LoginRequest request = new LoginRequest("asher@example.com", "Password@123");

        Set<ConstraintViolation<LoginRequest>> violations = validator.validate(request);

        assertTrue(violations.isEmpty());
        assertEquals("asher@example.com", request.getEmail());
        assertEquals("Password@123", request.getPassword());
    }

    @Test
    void defaultConstructorAndSettersShouldUpdateFields() {
        LoginRequest request = new LoginRequest();
        request.setEmail("doctor@hospital.com");
        request.setPassword("Secret1234");

        assertEquals("doctor@hospital.com", request.getEmail());
        assertEquals("Secret1234", request.getPassword());
        assertTrue(validator.validate(request).isEmpty());
    }

    @Test
    void invalidEmailAndBlankPasswordShouldProduceViolations() {
        LoginRequest request = new LoginRequest("invalid-email", " ");

        Set<ConstraintViolation<LoginRequest>> violations = validator.validate(request);

        assertEquals(2, violations.size());
    }
}
