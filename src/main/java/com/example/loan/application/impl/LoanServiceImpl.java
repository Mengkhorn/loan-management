package com.example.loan.application.impl;

import com.example.loan.api.dto.request.CreateLoanRequest;
import com.example.loan.api.dto.response.LoanResponse;
import com.example.loan.api.dto.response.ScheduleEntry;
import com.example.loan.api.mapper.LoanMapper;
import com.example.loan.application.service.LoanService;
import com.example.loan.domain.enums.LoanStatus;
import com.example.loan.domain.model.Customer;
import com.example.loan.domain.model.Loan;
import com.example.loan.domain.repository.CustomerRepository;
import com.example.loan.domain.repository.LoanRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class LoanServiceImpl implements LoanService {

    private final LoanRepository loanRepository;
    private final CustomerRepository customerRepository;

    public LoanServiceImpl(LoanRepository loanRepository, CustomerRepository customerRepository) {
        this.loanRepository = loanRepository;
        this.customerRepository = customerRepository;
    }

    @Override
    public LoanResponse createLoan(CreateLoanRequest request) {
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found: " + request.getCustomerId()));

        // simple monthly payment calc (annuity)
        double P = request.getPrincipalAmount();
        double r = request.getInterestRate() / 100.0 / 12.0;
        int n = request.getLoanTermMonths();
        double monthly = (r == 0) ? P / n : (P * r) / (1 - Math.pow(1 + r, -n));

        Loan loan = Loan.builder()
                .customer(customer)
                .principalAmount(P)
                .interestRate(request.getInterestRate())
                .loanTermMonths(n)
                .monthlyPayment(Math.round(monthly * 100.0) / 100.0)
                .remainingBalance(P)
                .status(LoanStatus.PENDING)
                .createdAt(LocalDate.now())
                .build();

        Loan saved = loanRepository.save(loan);
        return LoanMapper.toResponse(saved);
    }

    @Override
    public LoanResponse getLoan(Long id) {
        return loanRepository.findById(id)
                .map(LoanMapper::toResponse)
                .orElseThrow(() -> new RuntimeException("Loan not found: " + id));
    }

    @Override
    public List<LoanResponse> getAllLoans() {
        return loanRepository.findAll().stream().map(LoanMapper::toResponse).collect(Collectors.toList());
    }

    @Override
    public List<LoanResponse> getLoansByCustomer(Long customerId) {
        return loanRepository.findByCustomerId(customerId).stream().map(LoanMapper::toResponse).collect(Collectors.toList());
    }

    @Override
    public List<ScheduleEntry> getAmortizationSchedule(Long loanId) {
        Loan loan = loanRepository.findById(loanId).orElseThrow(() -> new RuntimeException("Loan not found: " + loanId));
        List<ScheduleEntry> schedule = new ArrayList<>();
        double balance = loan.getPrincipalAmount();
        double monthlyRate = loan.getInterestRate() / 100.0 / 12.0;
        int n = loan.getLoanTermMonths();
        double monthly = loan.getMonthlyPayment();

        LocalDate date = loan.getCreatedAt() != null ? loan.getCreatedAt() : LocalDate.now();

        for (int i = 1; i <= n; i++) {
            double interest = Math.round(balance * monthlyRate * 100.0) / 100.0;
            double principal = Math.round((monthly - interest) * 100.0) / 100.0;
            if (i == n) {
                principal = Math.round(balance * 100.0) / 100.0;
                monthly = Math.round((principal + interest) * 100.0) / 100.0;
            }
            balance = Math.round((balance - principal) * 100.0) / 100.0;
            date = date.plusMonths(1);
            schedule.add(ScheduleEntry.builder()
                    .paymentNumber(i)
                    .paymentDate(date)
                    .paymentAmount(monthly)
                    .principal(principal)
                    .interest(interest)
                    .remainingBalance(Math.max(0.0, balance))
                    .build());
        }
        return schedule;
    }
}
