package com.example.loan.application.impl;

import com.example.loan.api.dto.request.CreatePaymentRequest;
import com.example.loan.api.dto.response.PaymentResponse;
import com.example.loan.api.mapper.PaymentMapper;
import com.example.loan.application.service.PaymentService;
import com.example.loan.domain.enums.LoanStatus;
import com.example.loan.domain.model.Loan;
import com.example.loan.domain.model.Payment;
import com.example.loan.domain.repository.LoanRepository;
import com.example.loan.domain.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final LoanRepository loanRepository;

    public PaymentServiceImpl(PaymentRepository paymentRepository, LoanRepository loanRepository) {
        this.paymentRepository = paymentRepository;
        this.loanRepository = loanRepository;
    }

    @Override
    public PaymentResponse createPayment(CreatePaymentRequest request) {
        Loan loan = loanRepository.findById(request.getLoanId()).orElseThrow(() -> new RuntimeException("Loan not found: " + request.getLoanId()));

        LocalDate pd = request.getPaymentDate() != null ? request.getPaymentDate() : LocalDate.now();

        Payment p = Payment.builder()
                .loan(loan)
                .amount(request.getAmount())
                .paymentDate(pd)
                .status("COMPLETED")
                .build();

        // simple: reduce remaining balance
        double newBalance = loan.getRemainingBalance() - request.getAmount();
        loan.setRemainingBalance(Math.max(0.0, Math.round(newBalance * 100.0) / 100.0));
        if (loan.getRemainingBalance() <= 0) {
            loan.setStatus(LoanStatus.COMPLETED);
        } else if (loan.getStatus() == LoanStatus.PENDING) {
            loan.setStatus(LoanStatus.ACTIVE);
        }

        paymentRepository.save(p);
        loanRepository.save(loan);

        return PaymentMapper.toResponse(p);
    }

    @Override
    public PaymentResponse getPayment(Long id) {
        return paymentRepository.findById(id).map(PaymentMapper::toResponse).orElseThrow(() -> new RuntimeException("Payment not found: " + id));
    }

    @Override
    public List<PaymentResponse> getPaymentsByLoan(Long loanId) {
        return paymentRepository.findByLoanId(loanId).stream().map(PaymentMapper::toResponse).collect(Collectors.toList());
    }

    @Override
    public List<PaymentResponse> getAllPayments() {
        return paymentRepository.findAll().stream().map(PaymentMapper::toResponse).collect(Collectors.toList());
    }

    @Override
    public void deletePayment(Long id) {
        if (!paymentRepository.existsById(id)) throw new RuntimeException("Payment not found: " + id);
        paymentRepository.deleteById(id);
    }
}
