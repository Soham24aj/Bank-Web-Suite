package com.bank.dao;

import java.math.BigDecimal;
import java.time.Instant;

public class TransferResponse {

	
	private Long txnId;
    private String txnRef;

    private Long fromAccountId;
    private Long toAccountId;

    private BigDecimal amount;
    private String status;

    private BigDecimal fromBalanceBefore;
    private BigDecimal fromBalanceAfter;

    private BigDecimal toBalanceBefore;
    private BigDecimal toBalanceAfter;

    private Instant createdAt;
    private String createdAtIst;

    public TransferResponse() {}

    public Long getTxnId() { return txnId; }
    public void setTxnId(Long txnId) { this.txnId = txnId; }

    public String getTxnRef() { return txnRef; }
    public void setTxnRef(String txnRef) { this.txnRef = txnRef; }

    public Long getFromAccountId() { return fromAccountId; }
    public void setFromAccountId(Long fromAccountId) { this.fromAccountId = fromAccountId; }

    public Long getToAccountId() { return toAccountId; }
    public void setToAccountId(Long toAccountId) { this.toAccountId = toAccountId; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public BigDecimal getFromBalanceBefore() { return fromBalanceBefore; }
    public void setFromBalanceBefore(BigDecimal fromBalanceBefore) { this.fromBalanceBefore = fromBalanceBefore; }

    public BigDecimal getFromBalanceAfter() { return fromBalanceAfter; }
    public void setFromBalanceAfter(BigDecimal fromBalanceAfter) { this.fromBalanceAfter = fromBalanceAfter; }

    public BigDecimal getToBalanceBefore() { return toBalanceBefore; }
    public void setToBalanceBefore(BigDecimal toBalanceBefore) { this.toBalanceBefore = toBalanceBefore; }

    public BigDecimal getToBalanceAfter() { return toBalanceAfter; }
    public void setToBalanceAfter(BigDecimal toBalanceAfter) { this.toBalanceAfter = toBalanceAfter; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }

    public String getCreatedAtIst() { return createdAtIst; }
    public void setCreatedAtIst(String createdAtIst) { this.createdAtIst = createdAtIst; }
}
