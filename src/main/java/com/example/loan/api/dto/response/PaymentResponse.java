package com.example.loan.api.dto.response;

import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentResponse {
    private Long id;
    private Long loanId;
    private Double amount;
    private LocalDate paymentDate;
    private String status;
}
