package com.loan.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.loan.entity.LoanProduct;
import com.loan.repository.LoanProductRepository;

@Service
public class LoanProductService {

	private final LoanProductRepository loanProductRepository;
	
	public LoanProductService(LoanProductRepository loanProductRepository) {
        this.loanProductRepository = loanProductRepository;
    }

    // Used by EMI calculator & apply-loan screen
    public List<LoanProduct> getActiveLoanProducts() {
        return loanProductRepository.findByIsActiveTrue();
    }
}
