package com.loan.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.loan.entity.LoanProduct;
import com.loan.service.LoanProductService;

@RestController
@RequestMapping("/loan")
public class LoanProductController {

    private final LoanProductService loanProductService;

    public LoanProductController(LoanProductService loanProductService) {
        this.loanProductService = loanProductService;
    }

    // GET /loan/products
    @GetMapping("/products")
    public List<LoanProduct> getActiveLoanProducts() {
        return loanProductService.getActiveLoanProducts();
    }
}
