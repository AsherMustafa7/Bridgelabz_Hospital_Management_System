package com.asher.hospitalmanagement.security;

import com.asher.hospitalmanagement.entity.Role;
import com.asher.hospitalmanagement.entity.User;

import io.jsonwebtoken.JwtException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.UserDetails;

import static org.junit.jupiter.api.Assertions.*;

class JwtServiceTest {

    private static final String TEST_SECRET = "MDEyMzQ1Njc4OWFiY2RlZjAxMjM0NTY3ODlhYmNkZWY=";
    private static final long EXPIRATION_MS = 86400000L;

    private JwtService jwtService;
    private User user;
    private UserDetails userDetails;

    @BeforeEach
    void setUp() {
        jwtService = new JwtService(TEST_SECRET, EXPIRATION_MS);
        user = new User("Asher", "asher@example.com", "encoded-pass", Role.USER);
        userDetails = org.springframework.security.core.userdetails.User
                .withUsername("asher@example.com")
                .password("encoded-pass")
                .authorities("ROLE_USER")
                .build();
    }

    @Test
    void generateTokenAndExtractUsernameShouldMatchUserEmail() {
        String token = jwtService.generateToken(user);

        assertNotNull(token);
        assertFalse(token.isBlank());
        assertEquals("asher@example.com", jwtService.extractUsername(token));
        assertEquals(EXPIRATION_MS, jwtService.getExpiration());
    }

    @Test
    void isTokenValidShouldReturnTrueForMatchingUser() {
        String token = jwtService.generateToken(user);

        assertTrue(jwtService.isTokenValid(token, userDetails));
    }

    @Test
    void isTokenValidShouldReturnFalseForDifferentUser() {
        String token = jwtService.generateToken(user);
        UserDetails otherUser = org.springframework.security.core.userdetails.User
                .withUsername("other@example.com")
                .password("encoded-pass")
                .authorities("ROLE_USER")
                .build();

        assertFalse(jwtService.isTokenValid(token, otherUser));
    }

    @Test
    void expiredTokenShouldThrowJwtExceptionOnParse() {
        JwtService expiredJwtService = new JwtService(TEST_SECRET, -1000L);
        String expiredToken = expiredJwtService.generateToken(user);

        assertThrows(JwtException.class, () -> jwtService.extractUsername(expiredToken));
    }

    @Test
    void malformedTokenShouldThrowJwtException() {
        assertThrows(JwtException.class, () -> jwtService.extractUsername("not.a.valid.token"));
    }
}
