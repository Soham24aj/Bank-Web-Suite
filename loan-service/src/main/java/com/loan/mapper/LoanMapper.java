package com.loan.mapper;

import com.loan.dto.LoanApplicationResponse;
import com.loan.entity.LoanApplication;

public class LoanMapper {

	// Prevent object creation (utility class)
    private LoanMapper() {}

    public static LoanApplicationResponse toResponse(LoanApplication loan) {

        if (loan == null) {
            return null;
        }

        LoanApplicationResponse resp = new LoanApplicationResponse();

        resp.setLoanId(loan.getLoanId());
        resp.setLoanRef(loan.getLoanRef());
        resp.setProductCode(loan.getProductCode());


        resp.setPrincipalAmount(loan.getPrincipalAmount());
        resp.setTenureMonths(loan.getTenureMonths());
        resp.setInterestRate(loan.getInterestRate());
        resp.setEmiAmount(loan.getEmiAmount());

        resp.setStatus(loan.getStatus());

        resp.setAppliedAt(loan.getAppliedAt());
        resp.setReviewedBy(loan.getReviewedBy());
        resp.setReviewedAt(loan.getReviewedAt());
        resp.setRejectionReason(loan.getRejectionReason());

        return resp;
    }
}
