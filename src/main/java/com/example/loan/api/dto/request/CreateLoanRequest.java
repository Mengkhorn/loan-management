package com.example.loan.api.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateLoanRequest {
    @NotNull
    private Long customerId;
    @NotNull
    private Double principalAmount;
    @NotNull
    private Double interestRate;
    @NotNull
    private Integer loanTermMonths;
}
