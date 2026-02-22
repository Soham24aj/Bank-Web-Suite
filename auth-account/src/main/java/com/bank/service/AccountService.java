package com.bank.service;


import com.bank.entity.Account;
import com.bank.entity.User;
import com.bank.repository.AccountRepository;
//import com.bank.repository.KycRepository;
import com.bank.repository.UserRepository;



import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

//@Service
//public class AccountService {
//
//    @Autowired private AccountRepository repo;
//    @Autowired private UserRepository userRepo;
//    @Autowired private KycRepository kycRepo;
//
//    public Long open(String type, String currency) {
//        var email = org.springframework.security.core.context.SecurityContextHolder.getContext()
//            .getAuthentication().getName();
//        var user = userRepo.findByEmail(email).orElseThrow();
//
//        boolean kycApproved = kycRepo.existsByUserIdAndStatus(user.getId(), com.bank.entity.KycApplication.Status.APPROVED);
//
//        var acc = new com.bank.entity.Account();
//        acc.setUser(user);
//        acc.setType(com.bank.entity.Account.Type.valueOf(type));
//        acc.setCurrency(currency);
//        acc.setBalance(java.math.BigDecimal.ZERO);
//        acc.setOpenedAt(java.time.Instant.now());
//        acc.setStatus(kycApproved ? com.bank.entity.Account.Status.ACTIVE : com.bank.entity.Account.Status.PENDING);
//        acc.setAccountNumber(generateAccountNumber(user.getId()));
//        repo.save(acc);
//        return acc.getId();
//    }
//
//    private String generateAccountNumber(Long userId) {
//        return "SBIN" + String.format("%04d", userId) + System.currentTimeMillis();
//    }
//}


@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepo;

    @Autowired
    private UserRepository userRepo;

    public Long open(String email, Account.Type type, String currency) {

        // ✅ Fetch authenticated user from DB
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // ✅ Create account
        Account acc = new Account();
        acc.setUser(user);                 // link account to user
        acc.setType(type);
        acc.setCurrency(currency);
        acc.setStatus(Account.Status.PENDING);

        // ❌ DO NOT set accountNumber here
        // ❌ DO NOT set openedAt here
        // These are handled by @PrePersist in Account entity

        accountRepo.save(acc);             // triggers @PrePersist
        return acc.getId();
    }
}

