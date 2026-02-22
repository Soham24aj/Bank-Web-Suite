package com.loan.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.loan.entity.LoanEmiSchedule;

public interface LoanEmiScheduleRepository extends JpaRepository<LoanEmiSchedule, Long> {

	
	 // Fetch EMI schedule for a loan (sorted)
    List<LoanEmiSchedule> findByLoanIdOrderByEmiNoAsc(Long loanId);

    // Useful: delete schedule if you regenerate (optional)
    void deleteByLoanId(Long loanId);
    
    Optional<LoanEmiSchedule> findFirstByLoanIdAndStatusOrderByEmiNoAsc(Long loanId, String status);

    Optional<LoanEmiSchedule> findByLoanIdAndEmiNo(Long loanId, Integer emiNo);

    boolean existsByPaymentRef(String paymentRef);
}
