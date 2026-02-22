package com.bank.repository;

import com.bank.entity.Account.Status;
import com.bank.entity.KycApplication;
import com.bank.entity.User;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface KycRepository extends JpaRepository<KycApplication, Long> {
	
    boolean existsByUserIdAndStatus(Long userId, KycApplication.Status status);
    List<KycApplication> findByStatus(Status status);
    List<KycApplication> findByStatus(KycApplication.Status status);
    
    
 
    Optional<KycApplication> findByUserAndStatus(
    	    User user,
    	    KycApplication.Status status
    	);

}