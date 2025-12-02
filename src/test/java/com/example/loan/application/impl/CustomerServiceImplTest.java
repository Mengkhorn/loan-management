package com.example.loan.application.impl;

import com.example.loan.api.dto.request.CreateCustomerRequest;
import com.example.loan.application.service.CustomerService;
import com.example.loan.domain.model.Customer;
import com.example.loan.domain.repository.CustomerRepository;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@Import(CustomerServiceImpl.class)
public class CustomerServiceImplTest {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private CustomerService customerService;

    @Test
    public void testCreateCustomer() {
        CreateCustomerRequest req = CreateCustomerRequest.builder()
                .firstName("Test")
                .lastName("User")
                .email("test@example.com")
                .phone("0123")
                .address("Phnom Penh")
                .build();
        var resp = customerService.create(req);
        assertNotNull(resp.getId());
        assertEquals("Test", resp.getFirstName());
        assertTrue(customerRepository.existsById(resp.getId()));
    }
}
