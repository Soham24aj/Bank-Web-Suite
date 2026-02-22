package com.loan.controller;

import org.springframework.web.bind.annotation.*;

import com.loan.dto.EmiPaymentRequest;
import com.loan.entity.LoanEmiSchedule;
import com.loan.service.EmiPaymentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/loan")
public class EmiPaymentController {

	private final EmiPaymentService emiPaymentService;

    public EmiPaymentController(EmiPaymentService emiPaymentService) {
        this.emiPaymentService = emiPaymentService;
    }

    // POST /loan/{loanId}/pay-emi
//    http://localhost:8084/loan/5/pay-emi
    @PostMapping("/{loanId}/pay-emi")
    public LoanEmiSchedule payEmi(@PathVariable Long loanId,
                                  @Valid @RequestBody EmiPaymentRequest req) {

        return emiPaymentService.payEmi(loanId, req);
    }
}
