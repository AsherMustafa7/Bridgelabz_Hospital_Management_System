package com.asher.hospitalmanagement.entity;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class RoleTest {

    @Test
    void adminRoleShouldExistAndResolveByName() {
        assertEquals(Role.ADMIN, Role.valueOf("ADMIN"));
        assertTrue(Arrays.asList(Role.values()).contains(Role.ADMIN));
    }

    @Test
    void invalidRoleNameShouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> Role.valueOf("NON_EXISTENT_ROLE"));
    }
}
