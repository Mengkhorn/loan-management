package com.example.loan.api.mapper;

import com.example.loan.api.dto.response.LoanResponse;
import com.example.loan.domain.model.Loan;

public class LoanMapper {
    public static LoanResponse toResponse(Loan loan) {
        return LoanResponse.builder()
                .id(loan.getId())
                .customerId(loan.getCustomer() != null ? loan.getCustomer().getId() : null)
                .principalAmount(loan.getPrincipalAmount())
                .interestRate(loan.getInterestRate())
                .loanTermMonths(loan.getLoanTermMonths())
                .monthlyPayment(loan.getMonthlyPayment())
                .remainingBalance(loan.getRemainingBalance())
                .status(loan.getStatus() != null ? loan.getStatus().name() : null)
                .createdAt(loan.getCreatedAt())
                .build();
    }
}
