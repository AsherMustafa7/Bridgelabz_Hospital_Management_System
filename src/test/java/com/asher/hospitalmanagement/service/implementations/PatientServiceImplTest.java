package com.asher.hospitalmanagement.service.implementations;

import com.asher.hospitalmanagement.entity.Patient;
import com.asher.hospitalmanagement.repository.PatientRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PatientServiceImplTest {

    @Mock
    private PatientRepository patientRepository;

    @InjectMocks
    private PatientServiceImpl patientService;

    private Patient patient;

    @BeforeEach
    void setUp() {
        patient = new Patient(
                "John Doe",
                32,
                "Male",
                "Fever",
                "101 Elm Street",
                "9876543210"
        );
        patient.setId(1L);
    }

    @Test
    void createPatientShouldSaveAndReturnPatient() {
        when(patientRepository.save(patient)).thenReturn(patient);

        Patient result = patientService.createPatient(patient);

        assertEquals(1L, result.getId());
        assertEquals("John Doe", result.getName());
        verify(patientRepository).save(patient);
    }

    @Test
    void getAllPatientsShouldReturnListOfPatients() {
        Patient second = new Patient("Jane Doe", 28, "Female", "Cold", "202 Pine Rd", "9876543211");
        second.setId(2L);
        when(patientRepository.findAll()).thenReturn(List.of(patient, second));

        List<Patient> results = patientService.getAllPatients();

        assertEquals(2, results.size());
        assertEquals("John Doe", results.get(0).getName());
        assertEquals("Jane Doe", results.get(1).getName());
        verify(patientRepository).findAll();
    }

    @Test
    void getPatientByIdShouldReturnPatientWhenFound() {
        when(patientRepository.findById(1L)).thenReturn(Optional.of(patient));

        Patient result = patientService.getPatientById(1L);

        assertEquals(1L, result.getId());
        assertEquals("John Doe", result.getName());
        verify(patientRepository).findById(1L);
    }

    @Test
    void getPatientByIdShouldThrowExceptionWhenNotFound() {
        when(patientRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> patientService.getPatientById(99L)
        );

        assertEquals("Patient not found with ID: 99", exception.getMessage());
        verify(patientRepository).findById(99L);
    }

    @Test
    void updatePatientShouldModifyExistingFieldsAndSave() {
        Patient updatedDetails = new Patient(
                "John Updated",
                33,
                "Male",
                "Recovered",
                "999 New Street",
                "+919999888877"
        );

        when(patientRepository.findById(1L)).thenReturn(Optional.of(patient));
        when(patientRepository.save(patient)).thenReturn(patient);

        Patient result = patientService.updatePatient(1L, updatedDetails);

        assertEquals("John Updated", result.getName());
        assertEquals(33, result.getAge());
        assertEquals("Recovered", result.getDisease());
        assertEquals("999 New Street", result.getAddress());
        assertEquals("+919999888877", result.getPhoneNumber());
        verify(patientRepository).save(patient);
    }

    @Test
    void updatePatientShouldThrowExceptionWhenPatientDoesNotExist() {
        Patient updatedDetails = new Patient("Ghost", 40, "Male", "Flu", "Nowhere", "9876543210");
        when(patientRepository.findById(404L)).thenReturn(Optional.empty());

        assertThrows(
                RuntimeException.class,
                () -> patientService.updatePatient(404L, updatedDetails)
        );

        verify(patientRepository, never()).save(any());
    }

    @Test
    void deletePatientShouldRemoveExistingPatient() {
        when(patientRepository.findById(1L)).thenReturn(Optional.of(patient));

        patientService.deletePatient(1L);

        verify(patientRepository).delete(patient);
    }

    @Test
    void deletePatientShouldThrowExceptionWhenPatientDoesNotExist() {
        when(patientRepository.findById(404L)).thenReturn(Optional.empty());

        assertThrows(
                RuntimeException.class,
                () -> patientService.deletePatient(404L)
        );

        verify(patientRepository, never()).delete(any());
    }
}
