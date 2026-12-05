package com.asher.hospitalmanagement.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void parameterizedConstructorShouldPopulateAllFields() {
        User user = new User(
                "Asher Mustafa",
                "asher@example.com",
                "hashed-password",
                Role.ADMIN
        );

        assertNull(user.getId());
        assertEquals("Asher Mustafa", user.getName());
        assertEquals("asher@example.com", user.getEmail());
        assertEquals("hashed-password", user.getPassword());
        assertEquals(Role.ADMIN, user.getRole());
    }

    @Test
    void defaultConstructorAndSettersShouldUpdateAllFields() {
        User user = new User();
        user.setId(5L);
        user.setName("Dr. Alice");
        user.setEmail("alice@hospital.com");
        user.setPassword("encoded-pass");
        user.setRole(Role.ADMIN);

        assertEquals(5L, user.getId());
        assertEquals("Dr. Alice", user.getName());
        assertEquals("alice@hospital.com", user.getEmail());
        assertEquals("encoded-pass", user.getPassword());
        assertEquals(Role.ADMIN, user.getRole());
    }

    @Test
    void entityAnnotationsAndUniqueEmailConstraintShouldBeConfigured() throws NoSuchFieldException {
        assertTrue(User.class.isAnnotationPresent(Entity.class));

        Table table = User.class.getAnnotation(Table.class);
        assertNotNull(table);
        assertEquals("users", table.name());

        UniqueConstraint[] constraints = table.uniqueConstraints();
        assertEquals(1, constraints.length);
        assertEquals("uk_users_email", constraints[0].name());
        assertArrayEquals(new String[]{"email"}, constraints[0].columnNames());

        Field idField = User.class.getDeclaredField("id");
        assertTrue(idField.isAnnotationPresent(Id.class));
        assertEquals(GenerationType.IDENTITY, idField.getAnnotation(GeneratedValue.class).strategy());

        Field emailField = User.class.getDeclaredField("email");
        Column emailColumn = emailField.getAnnotation(Column.class);
        assertNotNull(emailColumn);
        assertFalse(emailColumn.nullable());
        assertEquals(150, emailColumn.length());

        Field roleField = User.class.getDeclaredField("role");
        Enumerated enumerated = roleField.getAnnotation(Enumerated.class);
        assertNotNull(enumerated);
        assertEquals(EnumType.STRING, enumerated.value());
    }
}
