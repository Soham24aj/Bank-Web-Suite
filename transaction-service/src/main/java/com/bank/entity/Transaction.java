package com.bank.entity;

import jakarta.persistence.*;


import java.math.BigDecimal;
import java.time.Instant;



@Entity
@Table(name = "transactions",
       indexes = {
         @Index(name = "idx_txn_account_date", columnList = "account_id, created_at"),
         @Index(name = "idx_txn_status", columnList = "status")
       })
public class Transaction {
	
	@Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
	  @Column(name = "txn_id")
	  private Long txnId;

	  @Column(name = "txn_ref", nullable = false, unique = true, length = 64)
	  private String txnRef;

	  @Column(name = "account_id", nullable = false)
	  private Long accountId;

	  @Enumerated(EnumType.STRING)
	  @Column(name = "txn_type", nullable = false)
	  private TxnType txnType;

	  @Column(name = "amount", nullable = false, precision = 15, scale = 2)
	  private BigDecimal amount;

	  @Enumerated(EnumType.STRING)
	  @Column(name = "status", nullable = false)
	  private TxnStatus status = TxnStatus.PENDING;

	  @Enumerated(EnumType.STRING)
	  @Column(name = "txn_mode", nullable = false)
	  private TxnMode txnMode;

	  @Column(name = "description", length = 255)
	  private String description;

	  @Column(name = "created_at", nullable = false, updatable = false)
	  private Instant createdAt;

	  @PrePersist
	  public void prePersist() {
	    this.createdAt = Instant.now();
	  }
	  
	  public Long getTxnId() { return txnId; }
	  public void setTxnId(Long txnId) { this.txnId = txnId; }

	  public String getTxnRef() { return txnRef; }
	  public void setTxnRef(String txnRef) { this.txnRef = txnRef; }

	  public Long getAccountId() { return accountId; }
	  public void setAccountId(Long accountId) { this.accountId = accountId; }

	  public TxnType getTxnType() { return txnType; }
	  public void setTxnType(TxnType txnType) { this.txnType = txnType; }

	  public BigDecimal getAmount() { return amount; }
	  public void setAmount(BigDecimal amount) { this.amount = amount; }

	  public TxnStatus getStatus() { return status; }
	  public void setStatus(TxnStatus status) { this.status = status; }

	  public TxnMode getTxnMode() { return txnMode; }
	  public void setTxnMode(TxnMode txnMode) { this.txnMode = txnMode; }

	  public String getDescription() { return description; }
	  public void setDescription(String description) { this.description = description; }

	  public Instant getCreatedAt() { return createdAt; }

	  public void setCreatedAt(Instant createdAt) {
		  this.createdAt = createdAt;
	  }
	  
	 

}
