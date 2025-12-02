package com.example.loan.api.dto.response;

import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ScheduleEntry {
    private Integer paymentNumber;
    private LocalDate paymentDate;
    private Double paymentAmount;
    private Double principal;
    private Double interest;
    private Double remainingBalance;
}
