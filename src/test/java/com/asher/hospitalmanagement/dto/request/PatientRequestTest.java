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

class PatientRequestTest {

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
    void validPatientRequestShouldHaveNoViolations() {
        PatientRequest request = new PatientRequest(
                "John Doe",
                30,
                "Male",
                "Asthma",
                "123 Main Street",
                "+919876543210"
        );

        Set<ConstraintViolation<PatientRequest>> violations = validator.validate(request);
        assertTrue(violations.isEmpty());
    }

    @Test
    void defaultConstructorAndSettersShouldUpdateAllFields() {
        PatientRequest request = new PatientRequest();
        request.setName("Jane Doe");
        request.setAge(27);
        request.setGender("Female");
        request.setDisease("Flu");
        request.setAddress("456 River Rd");
        request.setPhoneNumber("9876543210");

        assertEquals("Jane Doe", request.getName());
        assertEquals(27, request.getAge());
        assertEquals("Female", request.getGender());
        assertEquals("Flu", request.getDisease());
        assertEquals("456 River Rd", request.getAddress());
        assertEquals("9876543210", request.getPhoneNumber());
        assertTrue(validator.validate(request).isEmpty());
    }

    @Test
    void invalidFieldsShouldTriggerValidationViolations() {
        PatientRequest request = new PatientRequest(
                " ",
                0,
                "",
                "",
                "",
                "123-abc"
        );

        Set<ConstraintViolation<PatientRequest>> violations = validator.validate(request);

        assertEquals(6, violations.size());
    }

    @Test
    void nullAgeShouldTriggerNotNullViolation() {
        PatientRequest request = new PatientRequest(
                "John Doe",
                null,
                "Male",
                "Cold",
                "123 Street",
                "9876543210"
        );

        Set<ConstraintViolation<PatientRequest>> violations = validator.validate(request);

        assertEquals(1, violations.size());
        assertEquals("Patient age is required", violations.iterator().next().getMessage());
    }
}
