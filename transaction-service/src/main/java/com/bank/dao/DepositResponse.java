package com.bank.dao;

import java.math.BigDecimal;
import java.time.Instant;

public class DepositResponse {

	  private Long txnId;
	    private String txnRef;
	    private Long accountId;
	    private BigDecimal amount;
	    private BigDecimal balanceAfter;
	    private String status;
	    private Instant createdAt;
	    private String createdAtIst;


	    public DepositResponse() {}

	    public DepositResponse(Long txnId, String txnRef, Long accountId, BigDecimal amount,
	                           BigDecimal balanceAfter, String status, Instant createdAt,String createdAtIst) {
	        this.txnId = txnId;
	        this.txnRef = txnRef;
	        this.accountId = accountId;
	        this.amount = amount;
	        this.balanceAfter = balanceAfter;
	        this.status = status;
	        this.createdAt = createdAt;
	        this.createdAtIst=createdAtIst;
	    }

	    public String getCreatedAtIst() {
			return createdAtIst;
		}

		public void setCreatedAtIst(String createdAtIst) {
			this.createdAtIst = createdAtIst;
		}

		public Long getTxnId() { return txnId; }
	    public void setTxnId(Long txnId) { this.txnId = txnId; }

	    public String getTxnRef() { return txnRef; }
	    public void setTxnRef(String txnRef) { this.txnRef = txnRef; }

	    public Long getAccountId() { return accountId; }
	    public void setAccountId(Long accountId) { this.accountId = accountId; }

	    public BigDecimal getAmount() { return amount; }
	    public void setAmount(BigDecimal amount) { this.amount = amount; }

	    public BigDecimal getBalanceAfter() { return balanceAfter; }
	    public void setBalanceAfter(BigDecimal balanceAfter) { this.balanceAfter = balanceAfter; }

	    public String getStatus() { return status; }
	    public void setStatus(String status) { this.status = status; }

	    public Instant getCreatedAt() { return createdAt; }
	    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
