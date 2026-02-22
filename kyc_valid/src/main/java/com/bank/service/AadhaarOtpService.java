package com.bank.service;

import java.security.SecureRandom;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.*;

import com.bank.entity.AadhaarMaster;
import com.bank.entity.OtpVerification;
import com.bank.repo.AadhaarRepository;
import com.bank.repo.OtpRepository;

@Service
public class AadhaarOtpService {

    @Autowired private AadhaarRepository aadhaarRepo;
    @Autowired private OtpRepository otpRepo;
    @Autowired private Msg91SmsService smsService;

    public void sendOtp(String aadhaarNo) {

        AadhaarMaster a =
            aadhaarRepo.findById(aadhaarNo)
                .orElseThrow(() -> new RuntimeException("Aadhaar not found"));

        if (!"ACTIVE".equals(a.getStatus()))
            throw new RuntimeException("Aadhaar inactive");

        String otp = String.valueOf(
            100000 + new SecureRandom().nextInt(900000));

        OtpVerification ov = new OtpVerification();
        ov.setMobileNo(a.getMobileNo());
        ov.setOtpHash(BCrypt.hashpw(otp, BCrypt.gensalt()));
        ov.setExpiresAt(LocalDateTime.now().plusMinutes(5));
        ov.setVerified(false);
        otpRepo.save(ov);

        smsService.sendOtp(a.getMobileNo(), otp);
    }

    public boolean verifyOtp(String aadhaarNo, String otp) {

        AadhaarMaster a =
            aadhaarRepo.findById(aadhaarNo).orElseThrow();

        OtpVerification ov =
            otpRepo.findTopByMobileNoOrderByIdDesc(a.getMobileNo())
                .orElseThrow();

        if (ov.isVerified()) return false;
        if (ov.getExpiresAt().isBefore(LocalDateTime.now())) return false;

        boolean ok = BCrypt.checkpw(otp, ov.getOtpHash());
        if (ok) {
            ov.setVerified(true);
            otpRepo.save(ov);
        }
        return ok;
    }
}

