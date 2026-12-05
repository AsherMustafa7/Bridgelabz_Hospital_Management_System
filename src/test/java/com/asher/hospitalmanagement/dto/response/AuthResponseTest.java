package com.asher.hospitalmanagement.dto.response;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AuthResponseTest {

    @Test
    void allArgsConstructorShouldPopulateFields() {
        AuthResponse response = new AuthResponse("sample-jwt", "Bearer", 86400000L);

        assertEquals("sample-jwt", response.getToken());
        assertEquals("Bearer", response.getTokenType());
        assertEquals(86400000L, response.getExpiresIn());
    }

    @Test
    void defaultConstructorAndSettersShouldUpdateFields() {
        AuthResponse response = new AuthResponse();
        response.setToken("new-jwt");
        response.setTokenType("Bearer");
        response.setExpiresIn(3600000L);

        assertEquals("new-jwt", response.getToken());
        assertEquals("Bearer", response.getTokenType());
        assertEquals(3600000L, response.getExpiresIn());
    }
}
