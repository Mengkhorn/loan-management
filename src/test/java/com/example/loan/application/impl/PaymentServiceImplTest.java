package com.example.loan.application.impl;

import com.example.loan.api.dto.request.CreateLoanRequest;
import com.example.loan.api.dto.request.CreatePaymentRequest;
import com.example.loan.application.service.LoanService;
import com.example.loan.application.service.PaymentService;
import com.example.loan.domain.model.Customer;
import com.example.loan.domain.model.Loan;
import com.example.loan.domain.repository.CustomerRepository;
import com.example.loan.domain.repository.LoanRepository;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@Import({LoanServiceImpl.class, PaymentServiceImpl.class})
public class PaymentServiceImplTest {

    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private LoanRepository loanRepository;
    @Autowired
    private PaymentService paymentService;
    @Autowired
    private LoanService loanService;

    @Test
    public void testCreatePaymentReducesBalance() {
        Customer c = customerRepository.save(Customer.builder().firstName("A").lastName("B").build());
        var loanReq = CreateLoanRequest.builder()
                .customerId(c.getId())
                .principalAmount(1000.0)
                .interestRate(12.0)
                .loanTermMonths(10)
                .build();
        var loanResp = loanService.createLoan(loanReq);
        Loan loan = loanRepository.findById(loanResp.getId()).orElseThrow();
        CreatePaymentRequest p = CreatePaymentRequest.builder()
                .loanId(loan.getId())
                .amount(100.0)
                .build();
        var payResp = paymentService.createPayment(p);
        Loan updated = loanRepository.findById(loan.getId()).orElseThrow();
        assertTrue(updated.getRemainingBalance() < loan.getRemainingBalance());
    }
}
