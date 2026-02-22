//package com.loan.repository;
//
//import java.util.List;
//import java.util.Optional;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//
//import com.loan.entity.LoanApplication;
//
//public interface LoanApplicationRepository extends JpaRepository<LoanApplication, Long> {
//
//	
//	// Idempotency: prevent duplicate applications
//    boolean existsByLoanRef(String loanRef);
//
//    Optional<LoanApplication> findByLoanRef(String loanRef);
//
//    // Customer dashboard: show my loans (latest first)
//    List<LoanApplication> findByLoanId(long loanId);
//
//    // Manager dashboard: show pending loans
//    List<LoanApplication> findByStatusOrderByAppliedAtDesc(String status);
//}


package com.loan.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.loan.entity.LoanApplication;

public interface LoanApplicationRepository
        extends JpaRepository<LoanApplication, Long> {

    boolean existsByLoanRef(String loanRef);

    Optional<LoanApplication> findByLoanRef(String loanRef);

    List<LoanApplication> findByStatusOrderByAppliedAtDesc(String status);
}
