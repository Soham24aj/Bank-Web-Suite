package com.loan.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.loan.entity.LoanApplication;
import com.loan.entity.LoanEmiSchedule;
import com.loan.repository.LoanApplicationRepository;
import com.loan.repository.LoanEmiScheduleRepository;

@Service
public class LoanManagerService {

	 private final LoanApplicationRepository loanApplicationRepository;
	    private final LoanEmiScheduleRepository loanEmiScheduleRepository;

	    public LoanManagerService(LoanApplicationRepository loanApplicationRepository,
	                              LoanEmiScheduleRepository loanEmiScheduleRepository) {
	        this.loanApplicationRepository = loanApplicationRepository;
	        this.loanEmiScheduleRepository = loanEmiScheduleRepository;
	    }

	    // 1) Manager dashboard
	    public List<LoanApplication> getPendingLoans() {
	        return loanApplicationRepository.findByStatusOrderByAppliedAtDesc("PENDING");
	    }

	    // 2) Reject loan
	    @Transactional
	    public LoanApplication rejectLoan(Long loanId, Long managerId, String reason) {

	        LoanApplication loan = loanApplicationRepository.findById(loanId)
	                .orElseThrow(() -> new IllegalArgumentException("Loan not found: " + loanId));

	        if (!"PENDING".equalsIgnoreCase(loan.getStatus())) {
	            throw new IllegalStateException("Only PENDING loans can be rejected. Current: " + loan.getStatus());
	        }

	        loan.setStatus("REJECTED");
	        loan.setReviewedBy(managerId);
	        loan.setReviewedAt(Instant.now());
	        loan.setRejectionReason(reason);

	        // No EMI schedule for rejected loans
	        loan.setEmiAmount(null);

	        return loanApplicationRepository.save(loan);
	    }

	    // 3) Approve loan (EMI + schedule generation)
	    @Transactional
	    public LoanApplication approveLoan(Long loanId, Long managerId) {

	        LoanApplication loan = loanApplicationRepository.findById(loanId)
	                .orElseThrow(() -> new IllegalArgumentException("Loan not found: " + loanId));

	        if (!"PENDING".equalsIgnoreCase(loan.getStatus())) {
	            throw new IllegalStateException("Only PENDING loans can be approved. Current: " + loan.getStatus());
	        }

	        // A) Calculate EMI
	        BigDecimal emi = calculateEmi(
	                loan.getPrincipalAmount(),
	                loan.getInterestRate(),
	                loan.getTenureMonths()
	        );

	        loan.setEmiAmount(emi);
	        loan.setStatus("APPROVED");
	        loan.setReviewedBy(managerId);
	        loan.setReviewedAt(Instant.now());
	        loan.setRejectionReason(null);

	        LoanApplication saved = loanApplicationRepository.save(loan);

	        // B) Generate schedule
	        // If re-approve (shouldn't happen), clean old schedule
	        loanEmiScheduleRepository.deleteByLoanId(saved.getLoanId());

	        List<LoanEmiSchedule> scheduleRows = generateSchedule(saved);
	        loanEmiScheduleRepository.saveAll(scheduleRows);

	        return saved;
	    }

	    // ---------------- Helper Methods ----------------

	    private BigDecimal calculateEmi(BigDecimal principal, BigDecimal annualRatePercent, int months) {

	        if (months <= 0) throw new IllegalArgumentException("tenureMonths must be > 0");

	        // monthlyRate = annualRate / (12*100)
	        BigDecimal monthlyRate = annualRatePercent
	                .divide(BigDecimal.valueOf(12), 10, RoundingMode.HALF_UP)
	                .divide(BigDecimal.valueOf(100), 10, RoundingMode.HALF_UP);

	        // If rate is 0: EMI = P / n
	        if (monthlyRate.compareTo(BigDecimal.ZERO) == 0) {
	            return principal.divide(BigDecimal.valueOf(months), 2, RoundingMode.HALF_UP);
	        }

	        // Using double for pow, convert back to BigDecimal (acceptable for project)
	        double r = monthlyRate.doubleValue();
	        double pow = Math.pow(1 + r, months);

	        double emiDouble = principal.doubleValue() * r * pow / (pow - 1);

	        return BigDecimal.valueOf(emiDouble).setScale(2, RoundingMode.HALF_UP);
	    }

	    private List<LoanEmiSchedule> generateSchedule(LoanApplication loan) {

	        List<LoanEmiSchedule> rows = new ArrayList<>();

	        BigDecimal principal = loan.getPrincipalAmount();
	        BigDecimal emi = loan.getEmiAmount();

	        BigDecimal monthlyRate = loan.getInterestRate()
	                .divide(BigDecimal.valueOf(12), 10, RoundingMode.HALF_UP)
	                .divide(BigDecimal.valueOf(100), 10, RoundingMode.HALF_UP);

	        BigDecimal outstanding = principal;
	        LocalDate dueDate = LocalDate.now().plusMonths(1);

	        for (int i = 1; i <= loan.getTenureMonths(); i++) {

	            BigDecimal interestPart = outstanding.multiply(monthlyRate)
	                    .setScale(2, RoundingMode.HALF_UP);

	            BigDecimal principalPart = emi.subtract(interestPart)
	                    .setScale(2, RoundingMode.HALF_UP);

	            // Avoid negative outstanding in last EMI due to rounding
	            if (i == loan.getTenureMonths()) {
	                principalPart = outstanding;
	                interestPart = emi.subtract(principalPart).setScale(2, RoundingMode.HALF_UP);
	            }

	            outstanding = outstanding.subtract(principalPart).setScale(2, RoundingMode.HALF_UP);

	            LoanEmiSchedule row = new LoanEmiSchedule();
	            row.setLoanId(loan.getLoanId());
	            row.setEmiNo(i);
	            row.setDueDate(dueDate);

	            row.setEmiAmount(emi);
	            row.setPrincipalComponent(principalPart);
	            row.setInterestComponent(interestPart);
	            row.setStatus("DUE");

	            rows.add(row);

	            dueDate = dueDate.plusMonths(1);
	        }

	        return rows;
	    }
	
}
