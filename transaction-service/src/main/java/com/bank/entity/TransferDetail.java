package com.bank.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "transfer_details",
       indexes = {
         @Index(name = "idx_transfer_txn_id", columnList = "txn_id"),
         @Index(name = "idx_transfer_from_account", columnList = "from_account_id")
       })
public class TransferDetail {
	 @Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
	  @Column(name = "transfer_id")
	  private Long transferId;

	  // store txn_id (FK). We can map as plain field for simplicity.
	  @Column(name = "txn_id", nullable = false)
	  private Long txnId;

	  @Column(name = "from_account_id", nullable = false)
	  private Long fromAccountId;

	  @Column(name = "to_account_number", nullable = false, length = 20)
	  private String toAccountNumber;

	  @Column(name = "to_ifsc", nullable = false, length = 15)
	  private String toIfsc;

	  @Column(name = "beneficiary_id")
	  private Long beneficiaryId;

	  @Column(name = "remarks", length = 255)
	  private String remarks;
	  
	  public Long getTransferId() { 
		  return transferId; 
	  }
	  public Long getTxnId() { return txnId; }
	  public void setTxnId(Long txnId) { this.txnId = txnId; }

	  public Long getFromAccountId() { return fromAccountId; }
	  public void setFromAccountId(Long fromAccountId) { this.fromAccountId = fromAccountId; }

	  public String getToAccountNumber() { return toAccountNumber; }
	  public void setToAccountNumber(String toAccountNumber) { this.toAccountNumber = toAccountNumber; }

	  public String getToIfsc() { 
		  return toIfsc;
	  }
	  public void setToIfsc(String toIfsc) { 
		  this.toIfsc = toIfsc;
	  }

	  public Long getBeneficiaryId() 
	  { return beneficiaryId; 
	  }
	  public void setBeneficiaryId(Long beneficiaryId) { 
		  this.beneficiaryId = beneficiaryId;
	  }

	  public String getRemarks() { 
		  return remarks;
	  }
	  public void setRemarks(String remarks) { 
		  this.remarks = remarks;
	  }
}
