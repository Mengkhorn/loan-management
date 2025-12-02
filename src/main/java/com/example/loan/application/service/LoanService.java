package com.example.loan.application.service;

import com.example.loan.api.dto.request.CreateLoanRequest;
import com.example.loan.api.dto.response.LoanResponse;
import com.example.loan.api.dto.response.ScheduleEntry;

import java.util.List;

public interface LoanService {
    LoanResponse createLoan(CreateLoanRequest request);
    LoanResponse getLoan(Long id);
    List<LoanResponse> getAllLoans();
    List<LoanResponse> getLoansByCustomer(Long customerId);
    List<ScheduleEntry> getAmortizationSchedule(Long loanId);
}
