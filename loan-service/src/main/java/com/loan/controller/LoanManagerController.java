package com.loan.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.*;

import com.loan.dto.LoanApplicationResponse;
import com.loan.dto.RejectLoanRequest;
import com.loan.entity.LoanApplication;
import com.loan.mapper.LoanMapper;
import com.loan.service.LoanManagerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/loan/manager")
public class LoanManagerController {

	private final LoanManagerService loanManagerService;

    public LoanManagerController(LoanManagerService loanManagerService) {
        this.loanManagerService = loanManagerService;
    }

    // ✅ 1) Pending loans for manager dashboard
    // GET /loan/manager/pending
//    GET http://localhost:8084/loan/manager/pending
    @GetMapping("/pending")
    public List<LoanApplicationResponse> pendingLoans() {

        return loanManagerService.getPendingLoans()
                .stream()
                .map(LoanMapper::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ 2) Approve loan
    // POST /loan/manager/{loanId}/approve?managerId=9001
//    POST http://localhost:8084/loan/manager/3/approve?managerId=9001
    
    @PostMapping("/{loanId}/approve")
    public LoanApplicationResponse approveLoan(@PathVariable Long loanId,
                                               @RequestParam Long managerId) {

        LoanApplication approved = loanManagerService.approveLoan(loanId, managerId);
        return LoanMapper.toResponse(approved);
    }

    // ✅ 3) Reject loan
    // POST /loan/manager/{loanId}/reject
//    http://localhost:8084/loan/manager/4/reject
//    {
//    	  "managerId": 9001,
//    	  "reason"
    @PostMapping("/{loanId}/reject")
    public LoanApplicationResponse rejectLoan(@PathVariable Long loanId,
                                              @Valid @RequestBody RejectLoanRequest req) {

        LoanApplication rejected = loanManagerService.rejectLoan(loanId, req.getManagerId(), req.getReason());
        return LoanMapper.toResponse(rejected);
    }
}
