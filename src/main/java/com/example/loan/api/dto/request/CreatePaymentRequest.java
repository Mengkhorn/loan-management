package com.example.loan.api.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreatePaymentRequest {
    @NotNull
    private Long loanId;
    @NotNull
    private Double amount;
    private LocalDate paymentDate;
}
