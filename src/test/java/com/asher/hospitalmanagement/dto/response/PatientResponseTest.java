package com.asher.hospitalmanagement.dto.response;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PatientResponseTest {

    @Test
    void allArgsConstructorShouldPopulateAllFields() {
        PatientResponse response = new PatientResponse(
                1L,
                "John Doe",
                35,
                "Male",
                "Fever",
                "123 Main Street",
                "+919876543210"
        );

        assertEquals(1L, response.getId());
        assertEquals("John Doe", response.getName());
        assertEquals(35, response.getAge());
        assertEquals("Male", response.getGender());
        assertEquals("Fever", response.getDisease());
        assertEquals("123 Main Street", response.getAddress());
        assertEquals("+919876543210", response.getPhoneNumber());
    }

    @Test
    void defaultConstructorAndSettersShouldUpdateAllFields() {
        PatientResponse response = new PatientResponse();
        response.setId(2L);
        response.setName("Jane Smith");
        response.setAge(29);
        response.setGender("Female");
        response.setDisease("Migraine");
        response.setAddress("45 Park Ave");
        response.setPhoneNumber("9876543210");

        assertEquals(2L, response.getId());
        assertEquals("Jane Smith", response.getName());
        assertEquals(29, response.getAge());
        assertEquals("Female", response.getGender());
        assertEquals("Migraine", response.getDisease());
        assertEquals("45 Park Ave", response.getAddress());
        assertEquals("9876543210", response.getPhoneNumber());
    }
}
