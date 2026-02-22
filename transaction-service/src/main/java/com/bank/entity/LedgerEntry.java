package com.bank.entity;

import java.math.BigDecimal;
import java.time.Instant;

import jakarta.persistence.*;

@Entity
@Table(name = "ledger_entries",
       indexes = {
         @Index(name = "idx_ledger_account_date", columnList = "account_id, created_at"),
         @Index(name = "idx_ledger_txn_id", columnList = "txn_id")
       })

public class LedgerEntry {
	
	@Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
	  @Column(name = "entry_id")
	  private Long entryId;

	  @Column(name = "txn_id", nullable = false)
	  private Long txnId;

	  @Column(name = "account_id", nullable = false)
	  private Long accountId;

	  @Enumerated(EnumType.STRING)
	  @Column(name = "entry_type", nullable = false)
	  private EntryType entryType;

	  @Column(name = "amount", nullable = false, precision = 15, scale = 2)
	  private BigDecimal amount;

	  @Column(name = "balance_after", nullable = false, precision = 15, scale = 2)
	  private BigDecimal balanceAfter;

	  @Column(name = "created_at", nullable = false, updatable = false)
	  private Instant createdAt;

	  @PrePersist
	  public void prePersist() {
	    this.createdAt = Instant.now();
	  }

	  // getters/setters
	  public Long getEntryId() { return entryId; }

	  public Long getTxnId() { return txnId; }
	  public void setTxnId(Long txnId) { this.txnId = txnId; }

	  public Long getAccountId() { return accountId; }
	  public void setAccountId(Long accountId) { this.accountId = accountId; }

	  public EntryType getEntryType() { return entryType; }
	  public void setEntryType(EntryType entryType) { this.entryType = entryType; }

	  public BigDecimal getAmount() { return amount; }
	  public void setAmount(BigDecimal amount) { this.amount = amount; }

	  public BigDecimal getBalanceAfter() { return balanceAfter; }
	  public void setBalanceAfter(BigDecimal balanceAfter) { this.balanceAfter = balanceAfter; }

	  public Instant getCreatedAt() { return createdAt; }
	}

