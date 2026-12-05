package com.asher.hospitalmanagement.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DuplicateResourceExceptionTest {

    @Test
    void constructorShouldPreserveErrorMessage() {
        DuplicateResourceException exception =
                new DuplicateResourceException("An account with this email already exists");

        assertInstanceOf(RuntimeException.class, exception);
        assertEquals("An account with this email already exists", exception.getMessage());
    }
}
