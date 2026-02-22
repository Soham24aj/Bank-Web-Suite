package com.bank.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.entity.TransferDetail;


public interface TransferDetailRepository extends JpaRepository<TransferDetail, Long> {
	Optional<TransferDetail> findByTxnId(Long txnId);
}
