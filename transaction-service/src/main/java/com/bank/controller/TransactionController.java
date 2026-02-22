package com.bank.controller;


import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.dao.*;
import com.bank.service.TransactionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/tx")
public class TransactionController {
	
	
	private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping("/deposit")
    public DepositResponse deposit(@Valid @RequestBody DepositRequest request) {
        return transactionService.deposit(request);
    }
    
    //withdraw 
    
    @PostMapping("/withdraw")
    public WithdrawResponse withdraw(@Valid @RequestBody WithdrawRequest request) {
        return transactionService.withdraw(request);
    }
    
    //transfer
    
    @PostMapping("/transfer")
    public TransferResponse transfer(@Valid @RequestBody TransferRequest request) {
        return transactionService.transfer(request);
    }

}
