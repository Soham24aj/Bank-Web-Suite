package com.bank.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.*;

import com.bank.dto.SendOtpRequest;
import com.bank.dto.VerifyOtpRequest;
import com.bank.dto.VerifyOtpResponse;
import com.bank.service.AadhaarOtpService;

@RestController
@RequestMapping("/aadhaar")
public class AadhaarOtpController {

    @Autowired private AadhaarOtpService service;

    @PostMapping("/send-otp")
    public ResponseEntity<?> send(@RequestBody SendOtpRequest req) {
        service.sendOtp(req.getAadhaarNo());
        return ResponseEntity.ok("OTP sent");
    }

    @PostMapping("/verify-otp")
    public VerifyOtpResponse verify(@RequestBody VerifyOtpRequest req) {

        boolean ok =
            service.verifyOtp(req.getAadhaarNo(), req.getOtp());

        return new VerifyOtpResponse(req.getKycId(), ok);
    }
}

