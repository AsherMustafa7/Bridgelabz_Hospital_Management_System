package com.asher.hospitalmanagement.service.implementations;

import com.asher.hospitalmanagement.entity.Role;
import com.asher.hospitalmanagement.entity.User;
import com.asher.hospitalmanagement.repository.UserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserServiceImpl userService;

    private User user;

    @BeforeEach
    void setUp() {
        user = new User("Asher", "asher@example.com", "encoded-password", Role.ADMIN);
        user.setId(1L);
    }

    @Test
    void saveUserShouldPersistAndReturnUser() {
        when(userRepository.save(user)).thenReturn(user);

        User saved = userService.saveUser(user);

        assertEquals(1L, saved.getId());
        assertEquals("asher@example.com", saved.getEmail());
        verify(userRepository).save(user);
    }

    @Test
    void findByEmailShouldReturnUserWhenPresent() {
        when(userRepository.findByEmail("asher@example.com")).thenReturn(Optional.of(user));

        Optional<User> result = userService.findByEmail("asher@example.com");

        assertTrue(result.isPresent());
        assertEquals("Asher", result.get().getName());
        verify(userRepository).findByEmail("asher@example.com");
    }

    @Test
    void findByEmailShouldReturnEmptyWhenMissing() {
        when(userRepository.findByEmail("unknown@example.com")).thenReturn(Optional.empty());

        Optional<User> result = userService.findByEmail("unknown@example.com");

        assertTrue(result.isEmpty());
        verify(userRepository).findByEmail("unknown@example.com");
    }

    @Test
    void existsByEmailShouldDelegateToRepository() {
        when(userRepository.existsByEmail("asher@example.com")).thenReturn(true);
        when(userRepository.existsByEmail("missing@example.com")).thenReturn(false);

        assertTrue(userService.existsByEmail("asher@example.com"));
        assertFalse(userService.existsByEmail("missing@example.com"));
    }
}
