package com.example.loan.application.service;

import com.example.loan.api.dto.request.CreateCustomerRequest;
import com.example.loan.api.dto.request.UpdateCustomerRequest;
import com.example.loan.api.dto.response.CustomerResponse;

import java.util.List;

public interface CustomerService {
    CustomerResponse create(CreateCustomerRequest request);
    CustomerResponse update(Long id, UpdateCustomerRequest request);
    CustomerResponse getById(Long id);
    List<CustomerResponse> getAll();
    void delete(Long id);
}
