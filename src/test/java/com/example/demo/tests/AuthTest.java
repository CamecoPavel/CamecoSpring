package com.example.demo.tests;

import com.example.rentalservice.model.User;
import com.example.rentalservice.repository.UserRepository;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class AuthTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private UserRepository userRepository;

    @Test
    void registerUserAndSaveToDatabase() throws Exception {

        Map<String, String> request = new HashMap<>();

        request.put("username", "pavel");
        request.put("password", "123456");
        request.put("email", "pavel@test.com");

        mockMvc.perform(post("/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());

        Optional<User> savedUser =
                userRepository.findByUsername("pavel");

        Assertions.assertTrue(savedUser.isPresent());

        Assertions.assertEquals(
                "pavel@test.com",
                savedUser.get().getEmail()
        );

        Assertions.assertNotNull(savedUser.get().getPassword());
    }

    @Test
    void loginUserAndReceiveTokens() throws Exception {

        Map<String, String> registerRequest = new HashMap<>();

        registerRequest.put("username", "admin");
        registerRequest.put("password", "123456");
        registerRequest.put("email", "admin@test.com");

        mockMvc.perform(post("/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(registerRequest)))
                .andExpect(status().isOk());

        Map<String, String> loginRequest = new HashMap<>();

        loginRequest.put("username", "admin");
        loginRequest.put("password", "123456");

        mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(loginRequest)))
                .andExpect(status().isOk());
    }
}
