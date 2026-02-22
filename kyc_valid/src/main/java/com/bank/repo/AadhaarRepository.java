package com.bank.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.entity.AadhaarMaster;

public interface AadhaarRepository
extends JpaRepository<AadhaarMaster, String> {}
