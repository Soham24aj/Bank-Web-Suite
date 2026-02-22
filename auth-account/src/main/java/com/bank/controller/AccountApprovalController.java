package com.bank.controller;

import com.bank.entity.Account;
import com.bank.entity.KycApplication;
import com.bank.repository.AccountRepository;
import com.bank.repository.KycRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/accounts")
public class AccountApprovalController {

    @Autowired
    private AccountRepository accountRepo;

    @Autowired
    private KycRepository kycRepo;

    /**
     * MANAGER approves account
     * Allowed only if KYC is APPROVED
     */
//    @PostMapping("/approve/{id}")
//    @PreAuthorize("hasRole('MANAGER')")
//    public ResponseEntity<?> approve(@PathVariable Long id) {
//
//        Account acc = accountRepo.findById(id)
//                .orElseThrow(() -> new RuntimeException("Account not found"));
//
//        KycApplication kyc = kycRepo
//                .findByUser(acc.getUser())
//                .orElse(null);
//       
//        if (kyc == null || kyc.getStatus() != KycApplication.Status.APPROVED) {
//            return ResponseEntity
//                    .badRequest()
//                    .body("KYC not approved");
//        }
//
//        acc.setStatus(Account.Status.ACTIVE);
//        accountRepo.save(acc);
//
//        return ResponseEntity.ok(
//                Map.of(
//                        "accountId", id,
//                        "status", "ACTIVE"
//                )
//        );
//    }

    @PostMapping("/approve/{id}")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<?> approve(@PathVariable Long id) {

        Account acc = accountRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        boolean kycApproved = kycRepo
                .findByUserAndStatus(
                        acc.getUser(),
                        KycApplication.Status.APPROVED
                )
                .isPresent();

        if (!kycApproved) {
            return ResponseEntity
                    .badRequest()
                    .body("KYC not approved");
        }

        acc.setStatus(Account.Status.ACTIVE);
        accountRepo.save(acc);

        return ResponseEntity.ok(
                Map.of(
                        "accountId", id,
                        "status", "ACTIVE"
                )
        );
    }
 
    
    /**
     * MANAGER rejects account
     */
    @PostMapping("/reject/{id}")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<?> reject(@PathVariable Long id) {

        Account acc = accountRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        acc.setStatus(Account.Status.CLOSED);
        accountRepo.save(acc);

        return ResponseEntity.ok(
                Map.of(
                        "accountId", id,
                        "status", "REJECTED"
                )
        );
    }

    
    @GetMapping("/pending")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<?> listPendingAccounts() {

        List<Account> pendingAccounts =
                accountRepo.findByStatus(Account.Status.PENDING);

        List<Map<String, Object>> response = pendingAccounts.stream()
            .map(account -> {
                Map<String, Object> map = new HashMap<>();
                map.put("accountId", account.getId());
                map.put("accountNumber", account.getAccountNumber());
                map.put("accountType", account.getType().name());
                map.put("currency", account.getCurrency());
                map.put("status", account.getStatus().name());
                map.put("openedAt", account.getOpenedAt());
                map.put("userEmail", account.getUser().getEmail());
                return map;
            })
            .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }
    
//    @GetMapping("/my")
//    @PreAuthorize("hasRole('USER')")
//    public ResponseEntity<?> getMyAccount() {
//
//        try {
//            // 1️⃣ Get logged-in user's email from JWT
//            String email = SecurityContextHolder
//                    .getContext()
//                    .getAuthentication()
//                    .getName();
//
//            // 2️⃣ Fetch account from DB
//            Account acc = accountRepo.findByUserEmail(email)
//                    .orElseThrow(() -> new RuntimeException("Account not found"));
//
//            // 3️⃣ Prepare response
//            Map<String, Object> response = new HashMap<>();
//            response.put("accountNumber", acc.getAccountNumber());
//            response.put("accountType", acc.getType());
//            response.put("status", acc.getStatus());
//
//            return ResponseEntity.ok(response);
//
//        } catch (Exception e) {
//            return ResponseEntity
//                    .status(HttpStatus.NOT_FOUND)
//                    .body(Map.of(
//                            "status", 404,
//                            "error", "ACCOUNT_NOT_FOUND",
//                            "message", e.getMessage()
//                    ));
//        }
//    }
    


    @GetMapping("/my")
    public ResponseEntity<?> getActiveAccount() {

        // 1️⃣ Fetch all ACTIVE accounts
        List<Account> activeAccounts =
                accountRepo.findByStatus(Account.Status.ACTIVE);

        // 2️⃣ If none found → return reason
        if (activeAccounts == null || activeAccounts.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(Map.of(
                            "status", 404,
                            "error", "NO_ACTIVE_ACCOUNT",
                            "message", "No ACTIVE account found"
                    ));
        }

        // 3️⃣ Pick the first ACTIVE account
        Account acc = activeAccounts.get(0);

        // 4️⃣ Prepare response
        Map<String, Object> response = new HashMap<>();
        response.put("accountNumber", acc.getAccountNumber());
        response.put("accountType", acc.getType());
        response.put("status", acc.getStatus());

        return ResponseEntity.ok(response);
    }

}




