////package com.bank.controller;
////
////import com.bank.entity.KycApplication;
////import com.bank.repository.KycRepository;
////import org.springframework.beans.factory.annotation.Autowired;
////import org.springframework.http.ResponseEntity;
////import org.springframework.security.access.prepost.PreAuthorize;
////import org.springframework.web.bind.annotation.*;
////
////@RestController
////@RequestMapping("review")
////public class KycReviewController {
////
////    @Autowired private KycRepository repo;
////
////    @PostMapping("/{id}/approve")
////    @PreAuthorize("hasRole('MANAGER')")
////    public ResponseEntity<?> approve(@PathVariable Long id, @RequestBody java.util.Map<String,String> body) {
////        var kyc = repo.findById(id).orElseThrow();
////        kyc.setStatus(KycApplication.Status.APPROVED);
////        kyc.setRemarks(body.getOrDefault("remarks","Approved"));
////        repo.save(kyc);
////        return ResponseEntity.ok(java.util.Map.of("kycId", id, "status", "APPROVED"));
////    }
////
////    @PostMapping("/{id}/reject")
////    @PreAuthorize("hasRole('MANAGER')")
////    public ResponseEntity<?> reject(@PathVariable Long id, @RequestBody java.util.Map<String,String> body) {
////        var kyc = repo.findById(id).orElseThrow();
////        kyc.setStatus(KycApplication.Status.REJECTED);
////        kyc.setRemarks(body.getOrDefault("remarks","Rejected"));
////        repo.save(kyc);
////        return ResponseEntity.ok(java.util.Map.of("kycId", id, "status", "REJECTED"));
////    }
////}
//
//
//
//package com.bank.controller;
//
//import com.bank.entity.KycApplication;
//import com.bank.entity.KycApplication.Status;
//import com.bank.repository.KycRepository;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//import java.util.Map;
//
//
//@RestController
//@RequestMapping("/review")
//public class KycReviewController {
//
//    @Autowired
//    private KycRepository repo;
//
//    /**
//     * MANAGER approves KYC
//     * Aadhaar -> only if OTP_VERIFIED
//     */
//    @PostMapping("/{id}/approve")
//    @PreAuthorize("hasRole('MANAGER')")
//    public ResponseEntity<?> approve(
//            @PathVariable Long id,
//            @RequestBody Map<String, String> body) {
//
//        KycApplication kyc = repo.findById(id).orElseThrow();
//
//        // 🔒 CRITICAL BUSINESS RULE
//        if (kyc.getIdType() == KycApplication.IdType.AADHAAR &&
//            kyc.getStatus() != Status.OTP_VERIFIED) {
//
//            return ResponseEntity
//                .badRequest()
//                .body(Map.of(
//                    "kycId", id,
//                    "error", "Aadhaar verification pending"
//                ));
//        }
//
//        kyc.setStatus(Status.APPROVED);
//        kyc.setRemarks(body.getOrDefault("remarks", "Approved"));
//        repo.save(kyc);
//
//        return ResponseEntity.ok(
//            Map.of(
//                "kycId", id,
//                "status", Status.APPROVED.name()
//            )
//        );
//    }
//
//    /**
//     * MANAGER rejects KYC
//     */
//    @PostMapping("/{id}/reject")
//    @PreAuthorize("hasRole('MANAGER')")
//    public ResponseEntity<?> reject(
//            @PathVariable Long id,
//            @RequestBody Map<String, String> body) {
//
//        KycApplication kyc = repo.findById(id).orElseThrow();
//
//        kyc.setStatus(Status.REJECTED);
//        kyc.setRemarks(body.getOrDefault("remarks", "Rejected"));
//        repo.save(kyc);
//
//        return ResponseEntity.ok(
//            Map.of(
//                "kycId", id,
//                "status", Status.REJECTED.name()
//            )
//        );
//    }
//    
//    
//    @GetMapping("/pending")
//    @PreAuthorize("hasRole('MANAGER')")
//    public ResponseEntity<?> listPendingKycs() {
//
//        List<KycApplication> pendingKycs =
//                repo.findByStatus(KycApplication.Status.OTP_VERIFIED);
//
//        List<Map<String, Object>> response = pendingKycs.stream()
//            .map(kyc -> {
//                Map<String, Object> map = new java.util.HashMap<>();
//                map.put("kycId", kyc.getId());
//                map.put("userEmail", kyc.getUser().getEmail());
//                map.put("idType", kyc.getIdType().name());
//                map.put("idNumber", kyc.getIdNumber());
//                map.put("status", kyc.getStatus().name());
//                map.put("submittedAt", kyc.getSubmittedAt());
//                return map;
//            })
//            .toList(); // Java 16+
//
//        return ResponseEntity.ok(response);
//    }
//
//}

package com.bank.controller;

import com.bank.entity.KycApplication;
import com.bank.entity.KycApplication.Status;
import com.bank.repository.KycRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path = "/review", produces = MediaType.APPLICATION_JSON_VALUE)
public class KycReviewController {

    @Autowired
    private KycRepository repo;

    /**
     * MANAGER approves KYC
     * Aadhaar -> only if OTP_VERIFIED
     */
    @PostMapping(path = "/{id}/approve", consumes = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<?> approve(
            @PathVariable("id") Long id,
            @RequestBody Map<String, String> body) {

        KycApplication kyc = repo.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "KYC not found"));

        // 🔒 CRITICAL BUSINESS RULE
        if (kyc.getIdType() == KycApplication.IdType.AADHAAR &&
            kyc.getStatus() != Status.OTP_VERIFIED) {

            return ResponseEntity
                .badRequest()
                .body(Map.of(
                    "kycId", id,
                    "error", "Aadhaar verification pending"
                ));
        }

        kyc.setStatus(Status.APPROVED);
        kyc.setRemarks(body.getOrDefault("remarks", "Approved"));
        repo.save(kyc);

        return ResponseEntity.ok(
            Map.of(
                "kycId", id,
                "status", Status.APPROVED.name()
            )
        );
    }

    /**
     * MANAGER rejects KYC
     */
    @PostMapping(path = "/{id}/reject", consumes = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<?> reject(
            @PathVariable("id") Long id,
            @RequestBody Map<String, String> body) {

        KycApplication kyc = repo.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "KYC not found"));

        kyc.setStatus(Status.REJECTED);
        kyc.setRemarks(body.getOrDefault("remarks", "Rejected"));
        repo.save(kyc);

        return ResponseEntity.ok(
            Map.of(
                "kycId", id,
                "status", Status.REJECTED.name()
            )
        );
    }


    @GetMapping(path = "/pending")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<?> listPendingKycs() {

        List<KycApplication> pendingKycs =
                repo.findByStatus(KycApplication.Status.OTP_VERIFIED);

        List<Map<String, Object>> response = pendingKycs.stream()
            .map(kyc -> {
                Map<String, Object> map = new java.util.HashMap<>();
                map.put("kycId", kyc.getId());
                map.put("userEmail", kyc.getUser().getEmail());
                map.put("idType", kyc.getIdType().name());
                map.put("idNumber", kyc.getIdNumber());
                map.put("status", kyc.getStatus().name());
                map.put("submittedAt", kyc.getSubmittedAt());
                return map;
            })
            .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

}