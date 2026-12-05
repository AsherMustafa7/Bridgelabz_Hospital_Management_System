package com.asher.hospitalmanagement.repository;

import com.asher.hospitalmanagement.entity.Patient;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.TestPropertySource;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:hospital_repo_test;DB_CLOSE_DELAY=-1",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "spring.jpa.database-platform=org.hibernate.dialect.H2Dialect",
        "spring.jpa.show-sql=false"
})
class PatientRepositoryTest {

    @Autowired
    private PatientRepository patientRepository;

    @Test
    void saveAndFindByIdShouldPersistPatient() {
        Patient patient = new Patient(
                "John Doe",
                40,
                "Male",
                "Diabetes",
                "12 Oak Street",
                "9876543210"
        );

        Patient saved = patientRepository.save(patient);

        assertNotNull(saved.getId());

        Optional<Patient> found = patientRepository.findById(saved.getId());
        assertTrue(found.isPresent());
        assertEquals("John Doe", found.get().getName());
        assertEquals("Diabetes", found.get().getDisease());
    }

    @Test
    void findAllShouldReturnAllSavedPatients() {
        patientRepository.save(new Patient("Alice", 25, "Female", "Cold", "Addr 1", "9876543211"));
        patientRepository.save(new Patient("Bob", 50, "Male", "Asthma", "Addr 2", "9876543212"));

        List<Patient> patients = patientRepository.findAll();

        assertEquals(2, patients.size());
    }

    @Test
    void updatePatientShouldPersistModifiedFields() {
        Patient saved = patientRepository.save(
                new Patient("Charlie", 30, "Male", "Flu", "Old Address", "9876543213")
        );

        saved.setDisease("Recovered");
        saved.setAddress("New Address");
        patientRepository.saveAndFlush(saved);

        Patient updated = patientRepository.findById(saved.getId()).orElseThrow();
        assertEquals("Recovered", updated.getDisease());
        assertEquals("New Address", updated.getAddress());
    }

    @Test
    void deletePatientShouldRemoveRecordFromDatabase() {
        Patient saved = patientRepository.save(
                new Patient("Diana", 28, "Female", "Allergy", "Addr 3", "9876543214")
        );

        patientRepository.delete(saved);

        assertFalse(patientRepository.findById(saved.getId()).isPresent());
    }
}
