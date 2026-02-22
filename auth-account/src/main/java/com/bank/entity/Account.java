package com.bank.entity;

import java.security.SecureRandom;
import java.time.Instant;
import java.util.Random;

import jakarta.persistence.*;

@Entity
@Table(name="accounts")
public class Account {
	
	private static final SecureRandom random = new SecureRandom();

    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="user_id")
    private User user;

//    @Column(unique=true)
//    private String accountNumber;
    
    
    @Column(name = "account_number", unique = true, nullable = false)
    private long accountNumber;

    @Enumerated(EnumType.STRING)
    private Type type;

    private String currency;




    
    private java.time.Instant openedAt;

    @Enumerated(EnumType.STRING)
    private Status status;

    public enum Type { CURRENT,FIXED_DEPOSIT,SAVINGS }
    public enum Status { PENDING, ACTIVE, CLOSED }
    
    
    
    
    
    @PrePersist
    private void generateAccountNumber() {
        if (this.accountNumber == 0L) {
            long min = 100_000_000_000L;  // 12-digit min
            long range = 900_000_000_000L; // max - min + 1

            this.accountNumber = min + random.nextLong(range);
        }

        if (this.openedAt == null) {
            this.openedAt = Instant.now();
        }
    }

    
    
    
    
    
    
    
    
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	
	public long getAccountNumber() {
		return accountNumber;
	}




	public void setAccountNumber(long accountNumber) {
		this.accountNumber = accountNumber;
	}


	public Type getType() {
		return type;
	}
	public void setType(Type type) {
		this.type = type;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public java.time.Instant getOpenedAt() {
		return openedAt;
	}
	public void setOpenedAt(java.time.Instant openedAt) {
		this.openedAt = openedAt;
	}
	public Status getStatus() {
		return status;
	}
	public void setStatus(Status status) {
		this.status = status;
	}









	

    // getters/setters omitted for brevity
    
    
}
