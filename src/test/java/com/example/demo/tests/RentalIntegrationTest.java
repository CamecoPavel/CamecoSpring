package com.example.demo.tests;

import com.example.rentalservice.model.*;
import com.example.rentalservice.repository.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;

import java.time.LocalDate;
import java.util.Map;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
class RentalIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private UserRepository userRepository;

    @Test
    void createRental() throws Exception {


        User user = userRepository.save(
                User.builder()
                        .username("pavel1111")
                        .password("123456")
                        .role("ROLE_USER")
                        .email("pavel1111@test.com")
                        .build()
        );

        Item item = itemRepository.save(new Item());

        Map<String, Object> rental = Map.of(
                "item", Map.of("id", item.getId()),
                "user", Map.of("id", user.getId()),
                "startDate", LocalDate.now().toString(),
                "endDate", LocalDate.now().plusDays(3).toString(),
                "active", true,
                "pricePerDay", 500
        );

        mockMvc.perform(post("/rentals")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(rental)))
                .andExpect(status().isOk());
    }
}