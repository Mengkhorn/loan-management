package com.example.loan.api.dto.response;

import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanResponse {
    private Long id;
    private Long customerId;
    private Double principalAmount;
    private Double interestRate;
    private Integer loanTermMonths;
    private Double monthlyPayment;
    private Double remainingBalance;
    private String status;
    private LocalDate createdAt;
}
