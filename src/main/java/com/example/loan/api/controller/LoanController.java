package com.example.loan.api.controller;

import com.example.loan.api.dto.request.CreateLoanRequest;
import com.example.loan.api.dto.response.LoanResponse;
import com.example.loan.api.dto.response.ScheduleEntry;
import com.example.loan.application.service.LoanService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/loans")
@Validated
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @Operation(summary = "Create a new loan")
    @PostMapping
    public ResponseEntity<LoanResponse> create(@RequestBody CreateLoanRequest request) {
        return ResponseEntity.ok(loanService.createLoan(request));
    }

    @Operation(summary = "Get loan by id")
    @GetMapping("/{id}")
    public ResponseEntity<LoanResponse> get(@PathVariable Long id) {
        return ResponseEntity.ok(loanService.getLoan(id));
    }

    @Operation(summary = "List loans or by customer")
    @GetMapping
    public ResponseEntity<List<LoanResponse>> list(@RequestParam(required = false) Long customerId) {
        if (customerId != null) {
            return ResponseEntity.ok(loanService.getLoansByCustomer(customerId));
        }
        return ResponseEntity.ok(loanService.getAllLoans());
    }

    @Operation(summary = "Get amortization schedule for a loan")
    @GetMapping("/{id}/schedule")
    public ResponseEntity<List<ScheduleEntry>> schedule(@PathVariable Long id) {
        return ResponseEntity.ok(loanService.getAmortizationSchedule(id));
    }
}
