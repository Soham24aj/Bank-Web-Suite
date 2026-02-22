package com.loan.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.loan.entity.LoanProduct;

public interface LoanProductRepository extends JpaRepository<LoanProduct, Long> {

	// Used by UI: show only active products
    List<LoanProduct> findByIsActiveTrue();

    // Validate product exists by code
    Optional<LoanProduct> findByProductCode(String productCode);
}
