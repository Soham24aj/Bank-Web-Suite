package com.bank.service;

import java.time.Instant;
import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.bank.entity.*;
import com.bank.repo.*;


@Service
public class StatementService {
	
	
	private final LedgerEntryRepository ledgerEntryRepository;

    public StatementService(LedgerEntryRepository ledgerEntryRepository) {
        this.ledgerEntryRepository = ledgerEntryRepository;
    }

    public List<LedgerEntry> getMiniStatement(Long accountId, int limit) {
        int safeLimit = Math.min(Math.max(limit, 1), 50);
        return ledgerEntryRepository.findByAccountIdOrderByCreatedAtDesc(
                accountId, PageRequest.of(0, safeLimit)
        );
    }
    
    // full history
    
    public List<LedgerEntry> getHistory(Long accountId, Instant from, Instant to) {
        if (from == null || to == null) {
            throw new IllegalArgumentException("from and to are required");
        }
        if (!from.isBefore(to)) {
            throw new IllegalArgumentException("'from' must be before 'to'");
        }
        return ledgerEntryRepository.findByAccountIdAndCreatedAtBetweenOrderByCreatedAtAsc(
                accountId, from, to
        );
    }

}
