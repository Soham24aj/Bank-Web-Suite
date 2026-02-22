//package com.loan.service;
//
//import java.math.BigDecimal;
//
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import com.loan.entity.LoanApplication;
//import com.loan.entity.LoanProduct;
//import com.loan.repository.LoanApplicationRepository;
//import com.loan.repository.LoanProductRepository;
//
//@Service
//public class LoanApplicationService {
//
//	
//	private final LoanApplicationRepository loanApplicationRepository;
//    private final LoanProductRepository loanProductRepository;
//
//    public LoanApplicationService(LoanApplicationRepository loanApplicationRepository,
//                                  LoanProductRepository loanProductRepository) {
//        this.loanApplicationRepository = loanApplicationRepository;
//        this.loanProductRepository = loanProductRepository;
//    }
//
//    @Transactional
//    public LoanApplication applyLoan(LoanApplication req) {
//
//        // 1) Idempotency check (prevents duplicate applications)
//        if (loanApplicationRepository.existsByLoanRef(req.getLoanRef())) {
//            return loanApplicationRepository.findByLoanRef(req.getLoanRef()).get();
//        }
//
//        // 2) Validate product exists + is active
//        LoanProduct product = loanProductRepository.findByProductCode(req.getProductCode())
//                .orElseThrow(() -> new IllegalArgumentException("Invalid productCode: " + req.getProductCode()));
//
//        if (!Boolean.TRUE.equals(product.getIsActive())) {
//            throw new IllegalArgumentException("Loan product is inactive: " + req.getProductCode());
//        }
//
//        // 3) Validate ranges (amount, tenure, interest)
//        validateRanges(req, product);
//
//        // 4) Default status is PENDING (workflow starts here)
//        req.setStatus("PENDING");
//
//        // reviewed fields should be null at apply stage
//        req.setReviewedBy(null);
//        req.setReviewedAt(null);
//        req.setRejectionReason(null);
//
//        // 5) EMI amount should not be set at apply stage
//        req.setEmiAmount(null);
//
//        // 6) Save application
//        return loanApplicationRepository.save(req);
//    }
//
//    private void validateRanges(LoanApplication req, LoanProduct product) {
//
//        // Amount range
//        BigDecimal amt = req.getPrincipalAmount();
//        if (amt == null) {
//            throw new IllegalArgumentException("principalAmount is required");
//        }
//        if (amt.compareTo(product.getMinAmount()) < 0 || amt.compareTo(product.getMaxAmount()) > 0) {
//            throw new IllegalArgumentException("principalAmount out of range. Allowed: "
//                    + product.getMinAmount() + " to " + product.getMaxAmount());
//        }
//
//        // Tenure range
//        Integer tenure = req.getTenureMonths();
//        if (tenure == null) {
//            throw new IllegalArgumentException("tenureMonths is required");
//        }
//        if (tenure < product.getMinTenureMonths() || tenure > product.getMaxTenureMonths()) {
//            throw new IllegalArgumentException("tenureMonths out of range. Allowed: "
//                    + product.getMinTenureMonths() + " to " + product.getMaxTenureMonths());
//        }
//
//        // Interest range
//        BigDecimal rate = req.getInterestRate();
//        if (rate == null) {
//            throw new IllegalArgumentException("interestRate is required");
//        }
//        if (rate.compareTo(product.getMinInterestRate()) < 0 || rate.compareTo(product.getMaxInterestRate()) > 0) {
//            throw new IllegalArgumentException("interestRate out of range. Allowed: "
//                    + product.getMinInterestRate() + " to " + product.getMaxInterestRate());
//        }
//    }
//    public java.util.List<com.loan.entity.LoanApplication> getLoansByLoanId(long loanId) {
//        return loanApplicationRepository.findByLoanId(loanId);
//    }
//    
//    
//    
//  
//
//
//}
package com.loan.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.loan.entity.LoanApplication;
import com.loan.entity.LoanProduct;
import com.loan.repository.LoanApplicationRepository;
import com.loan.repository.LoanProductRepository;

@Service
public class LoanApplicationService {

    private final LoanApplicationRepository loanApplicationRepository;
    private final LoanProductRepository loanProductRepository;

    public LoanApplicationService(
            LoanApplicationRepository loanApplicationRepository,
            LoanProductRepository loanProductRepository) {

        this.loanApplicationRepository = loanApplicationRepository;
        this.loanProductRepository = loanProductRepository;
    }

    @Transactional
    public LoanApplication applyLoan(LoanApplication req) {

        // Idempotency
        if (loanApplicationRepository.existsByLoanRef(req.getLoanRef())) {
            return loanApplicationRepository
                    .findByLoanRef(req.getLoanRef())
                    .orElseThrow();
        }

        // Validate product
        LoanProduct product = loanProductRepository
                .findByProductCode(req.getProductCode())
                .orElseThrow(() ->
                        new IllegalArgumentException("Invalid productCode"));

        if (!Boolean.TRUE.equals(product.getIsActive())) {
            throw new IllegalArgumentException("Loan product inactive");
        }

        validateRanges(req, product);

        req.setStatus("PENDING");
        req.setReviewedBy(null);
        req.setReviewedAt(null);
        req.setRejectionReason(null);
        req.setEmiAmount(null);

        return loanApplicationRepository.save(req);
    }

    public LoanApplication getLoanById(Long loanId) {
        return loanApplicationRepository.findById(loanId)
                .orElseThrow(() ->
                        new RuntimeException("Loan not found with id: " + loanId));
    }

    public List<LoanApplication> getLoansByStatus(String status) {
        return loanApplicationRepository
                .findByStatusOrderByAppliedAtDesc(status);
    }

    private void validateRanges(LoanApplication req, LoanProduct product) {

        BigDecimal amt = req.getPrincipalAmount();
        if (amt.compareTo(product.getMinAmount()) < 0 ||
            amt.compareTo(product.getMaxAmount()) > 0) {
            throw new IllegalArgumentException("principalAmount out of range");
        }

        Integer tenure = req.getTenureMonths();
        if (tenure < product.getMinTenureMonths() ||
            tenure > product.getMaxTenureMonths()) {
            throw new IllegalArgumentException("tenureMonths out of range");
        }

        BigDecimal rate = req.getInterestRate();
        if (rate.compareTo(product.getMinInterestRate()) < 0 ||
            rate.compareTo(product.getMaxInterestRate()) > 0) {
            throw new IllegalArgumentException("interestRate out of range");
        }
    }
}
