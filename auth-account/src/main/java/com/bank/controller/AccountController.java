//package com.bank.controller;
//
//import com.bank.entity.Account;
//import com.bank.service.AccountService;
//
//import java.util.Map;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/accounts")
//public class AccountController {
//
//    @Autowired private AccountService service;
//
//    @PostMapping("/open")
//    public ResponseEntity<?> open(@RequestBody Map<String, String> req) {
//
//        Account.Type type = Account.Type.valueOf(req.get("type"));
//        String currency = req.get("currency");
//
//        Long id = service.open(type, currency);
//
//        return ResponseEntity.ok(
//            Map.of(
//                "accountId", id,
//                "status", "PENDING"
//            )
//        );
//    }
//
//}


package com.bank.controller;

import com.bank.entity.Account;
import com.bank.service.AccountService;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//@RestController
//@RequestMapping("/accounts")
//public class AccountController {
//
//    @Autowired
//    private AccountService service;
//
//    @PostMapping("/open")
//    public ResponseEntity<?> open(@RequestBody Map<String, String> req) {
//
//        Account.Type type = Account.Type.valueOf(req.get("type"));
//        String currency = req.get("currency");
//
//        Long id = service.open(type, currency);
//
//        return ResponseEntity.ok(
//            Map.of(
//                "accountId", id,
//                "status", "PENDING"
//            )
//        );
//    }
//}


@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private AccountService service;

    @PostMapping("/open")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> open(
            @RequestBody Map<String, String> req,
            Authentication auth) {

        // ✅ CORRECTION:
        // Account is now linked to authenticated user
        String email = auth.getName();

        Account.Type type = Account.Type.valueOf(req.get("type"));
        String currency = req.get("currency");

        Long id = service.open(email, type, currency);

        return ResponseEntity.ok(
                Map.of(
                        "accountId", id,
                        "status", "PENDING"
                )
        );
    }
}

