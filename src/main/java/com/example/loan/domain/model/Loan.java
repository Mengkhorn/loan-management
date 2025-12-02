package com.example.loan.domain.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "loans")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Loan {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "customer_id")
    private Customer customer;

    private Double principalAmount;
    private Double interestRate;
    private Integer loanTermMonths;
    private Double monthlyPayment;
    private Double remainingBalance;

    @Enumerated(EnumType.STRING)
    private com.example.loan.domain.enums.LoanStatus status;

    private LocalDate createdAt;
}
