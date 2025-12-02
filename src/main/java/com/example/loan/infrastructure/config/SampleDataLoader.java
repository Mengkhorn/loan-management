package com.example.loan.infrastructure.config;

import com.example.loan.domain.model.Customer;
import com.example.loan.domain.repository.CustomerRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class SampleDataLoader {

    private final CustomerRepository customerRepository;

    public SampleDataLoader(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @PostConstruct
    public void load() {
        if (customerRepository.count() == 0) {
            customerRepository.save(Customer.builder()
                    .firstName("John")
                    .lastName("Doe")
                    .phone("+85512345678")
                    .email("john@example.com")
                    .address("Phnom Penh")
                    .build());
            customerRepository.save(Customer.builder()
                    .firstName("Jane")
                    .lastName("Smith")
                    .phone("+85587654321")
                    .email("jane@example.com")
                    .address("Siem Reap")
                    .build());
        }
    }
}
