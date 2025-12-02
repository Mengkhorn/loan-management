package com.example.loan.api.mapper;

import com.example.loan.api.dto.response.CustomerResponse;
import com.example.loan.domain.model.Customer;

public class CustomerMapper {
    public static CustomerResponse toResponse(Customer c) {
        if (c == null) return null;
        return CustomerResponse.builder()
                .id(c.getId())
                .firstName(c.getFirstName())
                .lastName(c.getLastName())
                .phone(c.getPhone())
                .email(c.getEmail())
                .address(c.getAddress())
                .build();
    }
}
