package com.asher.hospitalmanagement.controller;

import com.asher.hospitalmanagement.dto.request.PatientRequest;
import com.asher.hospitalmanagement.dto.response.PatientResponse;
import com.asher.hospitalmanagement.entity.Patient;
import com.asher.hospitalmanagement.exception.GlobalExceptionHandler;
import com.asher.hospitalmanagement.exception.ResourceNotFoundException;
import com.asher.hospitalmanagement.mapper.PatientMapper;
import com.asher.hospitalmanagement.service.interfaces.PatientService;

import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class PatientControllerTest {

    @Mock
    private PatientService patientService;

    @Mock
    private PatientMapper patientMapper;

    @InjectMocks
    private PatientController patientController;

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    private PatientRequest validRequest;
    private Patient patient;
    private PatientResponse patientResponse;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(patientController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
        objectMapper = new ObjectMapper();

        validRequest = new PatientRequest(
                "John Doe",
                34,
                "Male",
                "Fever",
                "123 Main St",
                "+919876543210"
        );

        patient = new Patient("John Doe", 34, "Male", "Fever", "123 Main St", "+919876543210");
        patient.setId(1L);

        patientResponse = new PatientResponse(
                1L, "John Doe", 34, "Male", "Fever", "123 Main St", "+919876543210"
        );
    }

    @Test
    void createPatientShouldReturn201Created() throws Exception {
        when(patientMapper.toEntity(any(PatientRequest.class))).thenReturn(patient);
        when(patientService.createPatient(patient)).thenReturn(patient);
        when(patientMapper.toResponse(patient)).thenReturn(patientResponse);

        mockMvc.perform(post("/api/patients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(validRequest)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("John Doe"))
                .andExpect(jsonPath("$.disease").value("Fever"));
    }

    @Test
    void createPatientWithInvalidPayloadShouldReturn400() throws Exception {
        PatientRequest invalid = new PatientRequest("", 0, "", "", "", "invalid");

        mockMvc.perform(post("/api/patients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalid)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Validation Failed"))
                .andExpect(jsonPath("$.fieldErrors.name").exists())
                .andExpect(jsonPath("$.fieldErrors.age").exists())
                .andExpect(jsonPath("$.fieldErrors.phoneNumber").exists());

        verifyNoInteractions(patientService);
    }

    @Test
    void getAllPatientsShouldReturn200WithList() throws Exception {
        when(patientService.getAllPatients()).thenReturn(List.of(patient));
        when(patientMapper.toResponse(patient)).thenReturn(patientResponse);

        mockMvc.perform(get("/api/patients"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("John Doe"));
    }

    @Test
    void getPatientByIdShouldReturn200WhenFound() throws Exception {
        when(patientService.getPatientById(1L)).thenReturn(patient);
        when(patientMapper.toResponse(patient)).thenReturn(patientResponse);

        mockMvc.perform(get("/api/patients/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.phoneNumber").value("+919876543210"));
    }

    @Test
    void getPatientByIdShouldReturn404WhenNotFound() throws Exception {
        when(patientService.getPatientById(99L))
                .thenThrow(new ResourceNotFoundException("Patient not found with ID: 99"));

        mockMvc.perform(get("/api/patients/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.message").value("Patient not found with ID: 99"));
    }

    @Test
    void updatePatientShouldReturn200WithUpdatedResponse() throws Exception {
        when(patientMapper.toEntity(any(PatientRequest.class))).thenReturn(patient);
        when(patientService.updatePatient(eq(1L), any(Patient.class))).thenReturn(patient);
        when(patientMapper.toResponse(patient)).thenReturn(patientResponse);

        mockMvc.perform(put("/api/patients/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(validRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("John Doe"));
    }

    @Test
    void deletePatientShouldReturn204NoContent() throws Exception {
        doNothing().when(patientService).deletePatient(1L);

        mockMvc.perform(delete("/api/patients/1"))
                .andExpect(status().isNoContent());

        verify(patientService).deletePatient(1L);
    }
}
