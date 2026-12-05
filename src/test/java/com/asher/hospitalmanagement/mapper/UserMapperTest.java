package com.asher.hospitalmanagement.mapper;

import com.asher.hospitalmanagement.dto.request.RegisterRequest;
import com.asher.hospitalmanagement.entity.User;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserMapperTest {

    private UserMapper userMapper;

    @BeforeEach
    void setUp() {
        userMapper = new UserMapper();
    }

    @Test
    void toEntityShouldMapNameAndEmailWithoutPasswordOrRole() {
        RegisterRequest request = new RegisterRequest(
                "Asher Mustafa",
                "asher@example.com",
                "PlainPassword@123"
        );

        User user = userMapper.toEntity(request);

        assertNull(user.getId());
        assertEquals("Asher Mustafa", user.getName());
        assertEquals("asher@example.com", user.getEmail());
        assertNull(user.getPassword());
        assertNull(user.getRole());
    }
}
