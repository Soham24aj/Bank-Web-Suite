//package com.bank.controller;
//
//import java.io.IOException;
//import java.util.Map;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.MediaType;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.multipart.MultipartFile;
//
//import com.bank.entity.KycApplication;
//import com.bank.service.KycService;
//
//@RestController
//@RequestMapping("/kyc")
//public class KycController {
//
//    @Autowired
//    private KycService service;
//
//    @PostMapping(
//        value = "/submit",
//        consumes = MediaType.MULTIPART_FORM_DATA_VALUE
//    )
//    public ResponseEntity<?> submit(
//            @RequestParam KycApplication.IdType idType,
//            @RequestParam String idNumber,
//            @RequestPart MultipartFile photo,
//            @RequestPart MultipartFile signature,
//            @RequestPart MultipartFile idDoc
//    ) throws IOException {
//
//        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//        System.out.println("User: " + auth.getName());
//        System.out.println("Roles: " + auth.getAuthorities());
//
//        long id = service.submit(idType, idNumber, photo, signature, idDoc);
//        
//        
//
//        return ResponseEntity.ok(
//                Map.of("kycId", id, "status", "SUBMITTED")
//        );
//    }
//}



package com.bank.controller;

import java.io.IOException;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.bank.entity.KycApplication;
import com.bank.entity.KycApplication.Status;
import com.bank.service.KycService;

@RestController
@RequestMapping("/kyc")
public class KycController {

    @Autowired
    private KycService service;

    /**
     * USER submits KYC
     * Aadhaar  -> OTP_PENDING
     * PAN/Passport -> SUBMITTED
     */
    @PostMapping(
        value = "/submit",
        consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<?> submit(
            @RequestParam KycApplication.IdType idType,
            @RequestParam String idNumber,
            @RequestPart MultipartFile photo,
            @RequestPart MultipartFile signature,
            @RequestPart MultipartFile idDoc
    ) throws IOException {

        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();

        System.out.println("User: " + auth.getName());
        System.out.println("Roles: " + auth.getAuthorities());

        KycApplication kyc =
                service.submit(idType, idNumber, photo, signature, idDoc);

        if (idType == KycApplication.IdType.AADHAAR) {
            return ResponseEntity.ok(
                Map.of(
                    "kycId", kyc.getId(),
                    "status", Status.OTP_PENDING.name(),
                    "message", "OTP sent to registered mobile number"
                )
            );
        }

        return ResponseEntity.ok(
            Map.of(
                "kycId", kyc.getId(),
                "status", Status.SUBMITTED.name(),
                "message", "KYC submitted successfully"
            )
        );
    }

    /**
     * CALLED AFTER external verification (OTP success)
     * This will later be invoked by the new microservice
     */
    @PostMapping("/verify-external")
    public ResponseEntity<?> markExternallyVerified(
            @RequestParam Long kycId) {

        service.markOtpVerified(kycId);

        return ResponseEntity.ok(
            Map.of(
                "kycId", kycId,
                "status", Status.OTP_VERIFIED.name(),
                "message", "Identity verification completed"
            )
        );
    }
}

