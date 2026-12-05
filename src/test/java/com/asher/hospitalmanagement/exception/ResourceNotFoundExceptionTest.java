package com.asher.hospitalmanagement.exception;

import com.asher.hospitalmanagement.repository.PatientRepository;
import com.asher.hospitalmanagement.service.implementations.PatientServiceImpl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ResourceNotFoundExceptionTest {

    @Mock
    private PatientRepository patientRepository;

    @Test
    void constructorShouldPreserveErrorMessage() {
        ResourceNotFoundException exception =
                new ResourceNotFoundException("Patient not found with ID: 42");

        assertInstanceOf(RuntimeException.class, exception);
        assertEquals("Patient not found with ID: 42", exception.getMessage());
    }

    @Test
    void patientServiceShouldThrowResourceNotFoundExceptionWhenMissing() {
        PatientServiceImpl patientService = new PatientServiceImpl(patientRepository);
        when(patientRepository.findById(42L)).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> patientService.getPatientById(42L)
        );

        assertEquals("Patient not found with ID: 42", exception.getMessage());
    }
}
