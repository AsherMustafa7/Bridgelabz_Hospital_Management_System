package com.asher.hospitalmanagement.repository;

import com.asher.hospitalmanagement.entity.Role;
import com.asher.hospitalmanagement.entity.User;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.test.context.TestPropertySource;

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
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void saveAndFindByEmailShouldReturnPersistedUser() {
        User user = new User("Asher", "asher@hospital.com", "encoded-secret", Role.ADMIN);
        userRepository.saveAndFlush(user);

        Optional<User> found = userRepository.findByEmail("asher@hospital.com");

        assertTrue(found.isPresent());
        assertEquals("Asher", found.get().getName());
        assertEquals(Role.ADMIN, found.get().getRole());
    }

    @Test
    void findByEmailShouldReturnEmptyWhenEmailDoesNotExist() {
        Optional<User> found = userRepository.findByEmail("missing@hospital.com");

        assertTrue(found.isEmpty());
    }

    @Test
    void existsByEmailShouldReflectPresenceInDatabase() {
        userRepository.saveAndFlush(
                new User("Admin User", "admin@hospital.com", "encoded-pass", Role.ADMIN)
        );

        assertTrue(userRepository.existsByEmail("admin@hospital.com"));
        assertFalse(userRepository.existsByEmail("other@hospital.com"));
    }

    @Test
    void savingDuplicateEmailShouldViolateUniqueConstraint() {
        userRepository.saveAndFlush(
                new User("First User", "duplicate@hospital.com", "pass1", Role.ADMIN)
        );

        User duplicate = new User("Second User", "duplicate@hospital.com", "pass2", Role.ADMIN);

        assertThrows(
                DataIntegrityViolationException.class,
                () -> userRepository.saveAndFlush(duplicate)
        );
    }
}
