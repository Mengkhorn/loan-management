package com.example.loan.application.service;

import com.example.loan.api.dto.request.CreatePaymentRequest;
import com.example.loan.api.dto.response.PaymentResponse;

import java.util.List;

public interface PaymentService {
    PaymentResponse createPayment(CreatePaymentRequest request);
    PaymentResponse getPayment(Long id);
    List<PaymentResponse> getPaymentsByLoan(Long loanId);
    List<PaymentResponse> getAllPayments();
    void deletePayment(Long id);
}
