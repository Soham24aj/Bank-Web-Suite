package com.bank.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.entity.Transaction;


public interface TransactionRepository extends JpaRepository<Transaction, Long>{
	boolean existsByTxnRef(String txnRef);
	  Optional<Transaction> findByTxnRef(String txnRef);
}
