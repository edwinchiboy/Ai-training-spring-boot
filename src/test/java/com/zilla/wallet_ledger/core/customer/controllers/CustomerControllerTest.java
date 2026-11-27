package com.zilla.wallet_ledger.core.customer.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.zilla.wallet_ledger.core.customer.constants.CustomerStatus;
import com.zilla.wallet_ledger.core.customer.dtos.CreateCustomerRequest;
import com.zilla.wallet_ledger.core.customer.dtos.CustomerDto;
import com.zilla.wallet_ledger.core.customer.services.interfaces.CustomerService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CustomerController.class)
class CustomerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private CustomerService customerService;

    @Test
    void createCustomer_returnsCreatedResponse() throws Exception {
        final CreateCustomerRequest request = new CreateCustomerRequest();
        request.setFirstName("Ada");
        request.setLastName("Okafor");
        request.setEmail("ada@example.com");
        request.setPhoneNumber("+2348011111001");

        when(customerService.createCustomer(any(CreateCustomerRequest.class)))
                .thenReturn(CustomerDto.builder()
                        .id("cust-1")
                        .firstName("Ada")
                        .lastName("Okafor")
                        .email("ada@example.com")
                        .phoneNumber("+2348011111001")
                        .status(CustomerStatus.ACTIVE)
                        .build());

        mockMvc.perform(post("/api/v1/customers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.id").value("cust-1"))
                .andExpect(jsonPath("$.data.email").value("ada@example.com"));
    }

    @Test
    void createCustomer_rejectsInvalidEmail() throws Exception {
        final CreateCustomerRequest request = new CreateCustomerRequest();
        request.setFirstName("Ada");
        request.setLastName("Okafor");
        request.setEmail("invalid-email");
        request.setPhoneNumber("+2348011111001");

        mockMvc.perform(post("/api/v1/customers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Validation failed for supplied input."))
                .andExpect(jsonPath("$.data.email").exists());
    }
}
