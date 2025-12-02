package com.example.loan.application.impl;

import com.example.loan.api.dto.request.CreateCustomerRequest;
import com.example.loan.api.dto.request.UpdateCustomerRequest;
import com.example.loan.api.dto.response.CustomerResponse;
import com.example.loan.api.mapper.CustomerMapper;
import com.example.loan.application.service.CustomerService;
import com.example.loan.domain.model.Customer;
import com.example.loan.domain.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public CustomerResponse create(CreateCustomerRequest request) {
        Customer c = Customer.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .phone(request.getPhone())
                .email(request.getEmail())
                .address(request.getAddress())
                .build();
        Customer saved = customerRepository.save(c);
        return CustomerMapper.toResponse(saved);
    }

    @Override
    public CustomerResponse update(Long id, UpdateCustomerRequest request) {
        Customer c = customerRepository.findById(id).orElseThrow(() -> new RuntimeException("Customer not found: " + id));
        if (request.getFirstName() != null) c.setFirstName(request.getFirstName());
        if (request.getLastName() != null) c.setLastName(request.getLastName());
        if (request.getPhone() != null) c.setPhone(request.getPhone());
        if (request.getEmail() != null) c.setEmail(request.getEmail());
        if (request.getAddress() != null) c.setAddress(request.getAddress());
        Customer saved = customerRepository.save(c);
        return CustomerMapper.toResponse(saved);
    }

    @Override
    public CustomerResponse getById(Long id) {
        return customerRepository.findById(id).map(CustomerMapper::toResponse).orElseThrow(() -> new RuntimeException("Customer not found: " + id));
    }

    @Override
    public List<CustomerResponse> getAll() {
        return customerRepository.findAll().stream().map(CustomerMapper::toResponse).collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        if (!customerRepository.existsById(id)) throw new RuntimeException("Customer not found: " + id);
        customerRepository.deleteById(id);
    }
}
