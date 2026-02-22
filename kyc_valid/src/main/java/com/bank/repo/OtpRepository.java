package com.bank.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.entity.OtpVerification;

public interface OtpRepository
extends JpaRepository<OtpVerification, Long> {
Optional<OtpVerification>
findTopByMobileNoOrderByIdDesc(String mobileNo);
}