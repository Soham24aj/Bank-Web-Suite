package com.loan.service;

import java.time.Instant;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.loan.dto.EmiPaymentRequest;
import com.loan.entity.LoanApplication;
import com.loan.entity.LoanEmiSchedule;
import com.loan.exception.BadRequestException;
import com.loan.exception.ConflictException;
import com.loan.exception.NotFoundException;
import com.loan.repository.LoanApplicationRepository;
import com.loan.repository.LoanEmiScheduleRepository;

@Service
public class EmiPaymentService {

	
	private final LoanApplicationRepository loanApplicationRepository;
    private final LoanEmiScheduleRepository loanEmiScheduleRepository;

    public EmiPaymentService(LoanApplicationRepository loanApplicationRepository,
                             LoanEmiScheduleRepository loanEmiScheduleRepository) {
        this.loanApplicationRepository = loanApplicationRepository;
        this.loanEmiScheduleRepository = loanEmiScheduleRepository;
    }

    @Transactional
    public LoanEmiSchedule payEmi(Long loanId, EmiPaymentRequest req) {

        // 1) idempotency
        if (loanEmiScheduleRepository.existsByPaymentRef(req.getPaymentRef())) {
            throw new ConflictException("Duplicate paymentRef: " + req.getPaymentRef());
        }

        // 2) loan exists + must be approved
        LoanApplication loan = loanApplicationRepository.findById(loanId)
                .orElseThrow(() -> new NotFoundException("Loan not found: " + loanId));

        if (!"APPROVED".equals(loan.getStatus())) {
            throw new ConflictException("Loan is not APPROVED. Current status: " + loan.getStatus());
        }

        // 3) select EMI row: specific emiNo OR next due
        LoanEmiSchedule emi = (req.getEmiNo() != null)
                ? loanEmiScheduleRepository.findByLoanIdAndEmiNo(loanId, req.getEmiNo())
                    .orElseThrow(() -> new NotFoundException("EMI not found for emiNo: " + req.getEmiNo()))
                : loanEmiScheduleRepository.findFirstByLoanIdAndStatusOrderByEmiNoAsc(loanId, "DUE")
                    .orElseThrow(() -> new NotFoundException("No DUE EMI found for loanId: " + loanId));

        // 4) validate amount equals emiAmount
        if (req.getAmount().compareTo(emi.getEmiAmount()) != 0) {
            throw new BadRequestException("Amount must equal EMI amount: " + emi.getEmiAmount());
        }

        if ("PAID".equals(emi.getStatus())) {
            throw new ConflictException("EMI already PAID: emiNo=" + emi.getEmiNo());
        }

        // 5) mark paid
        emi.setStatus("PAID");
        emi.setPaidAt(Instant.now());
        emi.setPaymentRef(req.getPaymentRef());
        emi.setPaidAmount(req.getAmount());

        return loanEmiScheduleRepository.save(emi);
    }
}
