package com.bank.repo;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.entity.*;


public interface LedgerEntryRepository extends JpaRepository<LedgerEntry, Long>{
	Optional<LedgerEntry> findTopByAccountIdOrderByCreatedAtDesc(Long accountId);
	// Mini statement: latest N ledger entries for an account
	  List<LedgerEntry> findByAccountIdOrderByCreatedAtDesc(Long accountId, Pageable pageable);

	  // Full history: date range (inclusive start, exclusive end recommended)
	  List<LedgerEntry> findByAccountIdAndCreatedAtBetweenOrderByCreatedAtAsc(
	      Long accountId, Instant from, Instant to
	  );

	  // Helpful: get latest balance quickly
	  List<LedgerEntry> findTop1ByAccountIdOrderByCreatedAtDesc(Long accountId);
	  

}
