package com.asher.hospitalmanagement.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

class PatientTest {

    @Test
    void parameterizedConstructorShouldPopulateAllFields() {
        Patient patient = new Patient(
                "John Doe",
                35,
                "Male",
                "Fever",
                "123 Main Street",
                "+919876543210"
        );

        assertNull(patient.getId());
        assertEquals("John Doe", patient.getName());
        assertEquals(35, patient.getAge());
        assertEquals("Male", patient.getGender());
        assertEquals("Fever", patient.getDisease());
        assertEquals("123 Main Street", patient.getAddress());
        assertEquals("+919876543210", patient.getPhoneNumber());
    }

    @Test
    void defaultConstructorAndSettersShouldUpdateAllFields() {
        Patient patient = new Patient();
        patient.setId(10L);
        patient.setName("Jane Smith");
        patient.setAge(29);
        patient.setGender("Female");
        patient.setDisease("Migraine");
        patient.setAddress("45 Park Avenue");
        patient.setPhoneNumber("9876543210");

        assertEquals(10L, patient.getId());
        assertEquals("Jane Smith", patient.getName());
        assertEquals(29, patient.getAge());
        assertEquals("Female", patient.getGender());
        assertEquals("Migraine", patient.getDisease());
        assertEquals("45 Park Avenue", patient.getAddress());
        assertEquals("9876543210", patient.getPhoneNumber());
    }

    @Test
    void entityAnnotationsAndColumnConstraintsShouldBeConfigured() throws NoSuchFieldException {
        assertTrue(Patient.class.isAnnotationPresent(Entity.class));

        Table table = Patient.class.getAnnotation(Table.class);
        assertNotNull(table);
        assertEquals("patients", table.name());

        Field idField = Patient.class.getDeclaredField("id");
        assertTrue(idField.isAnnotationPresent(Id.class));
        GeneratedValue generatedValue = idField.getAnnotation(GeneratedValue.class);
        assertNotNull(generatedValue);
        assertEquals(GenerationType.IDENTITY, generatedValue.strategy());

        Field phoneField = Patient.class.getDeclaredField("phoneNumber");
        Column phoneColumn = phoneField.getAnnotation(Column.class);
        assertNotNull(phoneColumn);
        assertEquals("phone_number", phoneColumn.name());
        assertFalse(phoneColumn.nullable());
        assertEquals(15, phoneColumn.length());
    }
}
