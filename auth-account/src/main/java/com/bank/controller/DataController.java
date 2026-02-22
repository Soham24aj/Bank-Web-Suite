package com.bank.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.entity.Account;
import com.bank.entity.User;
import com.bank.repository.AccountRepository;
import com.bank.repository.KycRepository;
import com.bank.repository.UserRepository;


@RestController
@RequestMapping("/data")
public class DataController {

    private final AccountRepository accountRepository;
	
    @Autowired
    private UserRepository repo;

    @Autowired
    private AccountRepository accountRepo;

    @Autowired
    private KycRepository kycRepo;

    DataController(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    
    @GetMapping("/users")
    public ResponseEntity<?> getLoggedInUserDetails() {

        try {
            String email = SecurityContextHolder
                    .getContext()
                    .getAuthentication()
                    .getName();

            User user = repo.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            Map<String, Object> response = new java.util.HashMap<>();
            response.put("email", user.getEmail());
            response.put("fullName", user.getFullName());
            response.put("phone", user.getPhone());
            response.put("dob", user.getDob());
            response.put("addressLine1", user.getAddressLine1());
            response.put("addressLine2", user.getAddressLine2());
            response.put("city", user.getCity());
            response.put("state", user.getState());
            response.put("postalCode", user.getPostalCode());
            response.put("country", user.getCountry());
            response.put("role", user.getRole().name());


            return ResponseEntity.ok(response);

        } catch (Exception e) {
            return ResponseEntity
                    .status(404)
                    .body(Map.of(
                            "status", 404,
                            "error", "USER_NOT_FOUND",
                            "message", e.getMessage()
                    ));
        }
    }
    
    
    
//    @GetMapping("/pending")
//    @PreAuthorize("hasRole('MANAGER')")
//    public ResponseEntity<?> listPendingAccounts() {
//
//        List<Account> pendingAccounts =
//                accountRepo.findByStatus(Account.Status.PENDING);
//
//        List<Map<String, Object>> response = pendingAccounts.stream()
//            .map(account -> {
//                Map<String, Object> map = new HashMap<>();
//                map.put("accountId", account.getId());
//                map.put("accountNumber", account.getAccountNumber());
//                map.put("accountType", account.getType().name());
//                map.put("currency", account.getCurrency());
//                map.put("status", account.getStatus().name());
//                map.put("openedAt", account.getOpenedAt());
//                map.put("userEmail", account.getUser().getEmail());
//                return map;
//            })
//            .collect(Collectors.toList());
//
//        return ResponseEntity.ok(response);
//    }
//
// 


}
