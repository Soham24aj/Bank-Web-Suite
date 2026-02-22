//package com.loan.controller;
//
//import java.util.List;
//import java.util.stream.Collectors;
//
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.loan.dto.ApplyLoanRequest;
//import com.loan.dto.LoanApplicationResponse;
//import com.loan.entity.LoanApplication;
//import com.loan.mapper.LoanMapper;
//import com.loan.service.LoanApplicationService;
//
//import jakarta.validation.Valid;
//
//@RestController
//@RequestMapping("/loan")
//public class LoanApplicationController {
//
//    private final LoanApplicationService loanApplicationService;
//
//    public LoanApplicationController(LoanApplicationService loanApplicationService) {
//        this.loanApplicationService = loanApplicationService;
//    }
//
//    // Apply Loan
//    // POST /loan/apply
//    @PostMapping("/apply")
//    public LoanApplicationResponse applyLoan(@Valid @RequestBody ApplyLoanRequest req) {
//
//        // Convert DTO -> Entity (controller job)
//        LoanApplication entity = new LoanApplication();
//        entity.setLoanRef(req.getLoanRef());
//        entity.setProductCode(req.getProductCode());
//
//
//        entity.setPrincipalAmount(req.getPrincipalAmount());
//        entity.setTenureMonths(req.getTenureMonths());
//        entity.setInterestRate(req.getInterestRate());
//
//        entity.setApplicantMonthlyIncome(req.getApplicantMonthlyIncome());
//        entity.setApplicantCity(req.getApplicantCity());
//        entity.setApplicantDob(req.getApplicantDob());
//        entity.setApplicantMobile(req.getApplicantMobile());
//        entity.setRemarks(req.getRemarks());
//
//        LoanApplication saved = loanApplicationService.applyLoan(entity);
//
//        // Entity -> DTO
//        return LoanMapper.toResponse(saved);
//    }
//    
// // My Loans (Customer Dashboard)
//    // GET /loan/my?userId=101
//    @GetMapping("/my")
//    public List<LoanApplicationResponse> myLoans(@RequestParam Long loanId) {
//
//        Object loanId;
//		return loanApplicationService.getLoansByLoanId(loanId)
//                .stream()
//                .map(LoanMapper::toResponse)
//                .collect(Collectors.toList());
//    }
//    
//    
//}
//
//
////{
////	  "loanRef": "LN-1001",
////	  "productCode": "HOME",
////	  "userId": 101,
////	  "accountId": 5001,
////	  "principalAmount": 500000,
////	  "tenureMonths": 120,
////	  "interestRate": 11.5,
////	  "applicantMonthlyIncome": 60000,
////	  "applicantCity": "Pune",
////	  "applicantMobile": "9999999999",
////	  "remarks": "Need home loan"
////	}
//
//
////{
////	  "loanRef": "LN-1001",
////	  "productCode": "HOME",
////	  "userId": 101,
////	  "principalAmount": 500000,
////	  "tenureMonths": 120,
////	  "interestRate": 11.5
////	}
//


package com.loan.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.*;

import com.loan.dto.ApplyLoanRequest;
import com.loan.dto.LoanApplicationResponse;
import com.loan.entity.LoanApplication;
import com.loan.mapper.LoanMapper;
import com.loan.service.LoanApplicationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/loan")
public class LoanApplicationController {

    private final LoanApplicationService loanApplicationService;

    public LoanApplicationController(LoanApplicationService loanApplicationService) {
        this.loanApplicationService = loanApplicationService;
    }

    // ================= APPLY LOAN =================
    // POST /loan/apply
    @PostMapping("/apply")
    public LoanApplicationResponse applyLoan(
            @Valid @RequestBody ApplyLoanRequest req) {

        LoanApplication entity = new LoanApplication();
        entity.setLoanRef(req.getLoanRef());
        entity.setProductCode(req.getProductCode());

        entity.setPrincipalAmount(req.getPrincipalAmount());
        entity.setTenureMonths(req.getTenureMonths());
        entity.setInterestRate(req.getInterestRate());

        entity.setApplicantMonthlyIncome(req.getApplicantMonthlyIncome());
        entity.setApplicantCity(req.getApplicantCity());
        entity.setApplicantDob(req.getApplicantDob());
        entity.setApplicantMobile(req.getApplicantMobile());
        entity.setRemarks(req.getRemarks());

        LoanApplication saved = loanApplicationService.applyLoan(entity);
        return LoanMapper.toResponse(saved);
    }

    // ================= GET LOAN BY LOAN ID =================
    // GET /loan/{loanId}
    @GetMapping("/{loanId}")
    public LoanApplicationResponse getLoanById(@PathVariable Long loanId) {

        LoanApplication loan = loanApplicationService.getLoanById(loanId);
        return LoanMapper.toResponse(loan);
    }

    // ================= LIST LOANS BY STATUS =================
    // GET /loan/status?status=PENDING
    @GetMapping("/status")
    public List<LoanApplicationResponse> getLoansByStatus(
            @RequestParam String status) {

        return loanApplicationService.getLoansByStatus(status)
                .stream()
                .map(LoanMapper::toResponse)
                .collect(Collectors.toList());
    }
}

