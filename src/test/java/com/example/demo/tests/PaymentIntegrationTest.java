package com.example.demo.tests;

import com.example.rentalservice.model.*;
import com.example.rentalservice.repository.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Map;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
class PaymentIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private RentalRepository rentalRepository;

    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private UserRepository userRepository;

    @Test
    void createPayment() throws Exception {

        User user = userRepository.save(
                User.builder()
                        .username("pavel")
                        .email("p@test.com")
                        .password("123456")
                        .role("ROLE_USER")
                        .build()
        );

        Item item = itemRepository.save(
                Item.builder()
                        .name("Laptop")
                        .description("Test item")
                        .pricePerDay(10.0)
                        .build()
        );

        Rental rental = new Rental();
        rental.setUser(user);
        rental.setItem(item);

        rental.setStartDate(java.time.LocalDate.now());
        rental.setEndDate(java.time.LocalDate.now().plusDays(7));
        rental = rentalRepository.save(rental);

        Map<String, Object> payment = Map.of(
                "amount", 1000,
                "status", "CREATED"
        );

        mockMvc.perform(post("/payments")
                        .param("rentalId", String.valueOf(rental.getId()))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(payment)))
                .andExpect(status().isOk());
    }
}