package com.example.loan.api.mapper;

import com.example.loan.api.dto.response.PaymentResponse;
import com.example.loan.domain.model.Payment;

public class PaymentMapper {
    public static PaymentResponse toResponse(Payment p) {
        if (p == null) return null;
        return PaymentResponse.builder()
                .id(p.getId())
                .loanId(p.getLoan() != null ? p.getLoan().getId() : null)
                .amount(p.getAmount())
                .paymentDate(p.getPaymentDate())
                .status(p.getStatus())
                .build();
    }
}
