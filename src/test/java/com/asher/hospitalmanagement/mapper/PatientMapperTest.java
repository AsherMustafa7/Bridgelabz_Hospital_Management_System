package com.asher.hospitalmanagement.mapper;

import com.asher.hospitalmanagement.dto.request.PatientRequest;
import com.asher.hospitalmanagement.dto.response.PatientResponse;
import com.asher.hospitalmanagement.entity.Patient;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PatientMapperTest {

    private PatientMapper patientMapper;

    @BeforeEach
    void setUp() {
        patientMapper = new PatientMapper();
    }

    @Test
    void toEntityShouldMapAllRequestFields() {
        PatientRequest request = new PatientRequest(
                "Alice Brown",
                42,
                "Female",
                "Hypertension",
                "78 Lake View",
                "+919876543210"
        );

        Patient patient = patientMapper.toEntity(request);

        assertNull(patient.getId());
        assertEquals("Alice Brown", patient.getName());
        assertEquals(42, patient.getAge());
        assertEquals("Female", patient.getGender());
        assertEquals("Hypertension", patient.getDisease());
        assertEquals("78 Lake View", patient.getAddress());
        assertEquals("+919876543210", patient.getPhoneNumber());
    }

    @Test
    void toResponseShouldMapAllEntityFieldsIncludingId() {
        Patient patient = new Patient(
                "Bob White",
                55,
                "Male",
                "Arthritis",
                "90 Hill Road",
                "9876543210"
        );
        patient.setId(7L);

        PatientResponse response = patientMapper.toResponse(patient);

        assertEquals(7L, response.getId());
        assertEquals("Bob White", response.getName());
        assertEquals(55, response.getAge());
        assertEquals("Male", response.getGender());
        assertEquals("Arthritis", response.getDisease());
        assertEquals("90 Hill Road", response.getAddress());
        assertEquals("9876543210", response.getPhoneNumber());
    }
}
