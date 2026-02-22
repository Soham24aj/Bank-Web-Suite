package com.bank.controller;

import com.bank.dto.AuthResponse;
import com.bank.dto.LoginRequest;
import com.bank.dto.RegisterRequest;
import com.bank.entity.*;

import com.bank.repository.UserRepository;
import com.bank.service.JwtService;

import jakarta.validation.Valid;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository repo;

    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    private JwtService jwtService;

    @PostMapping("/register")
    public ResponseEntity<?> register(
            @Valid @RequestBody RegisterRequest req) {

        // ✅ Using RegisterRequest DTO (you already had it)
        if (repo.existsByEmail(req.getEmail())) {
            return ResponseEntity.badRequest().body("Email already exists");
        }

        User user = new User();
        user.setEmail(req.getEmail());
        user.setPassword(encoder.encode(req.getPassword()));
        

        // ✅ Role is SET SERVER-SIDE (client cannot control role)
        user.setRole(Role.USER);
//
//        // Optional fields from your DTO (if present in entity)
        user.setFullName(req.getFullName());
        user.setPhone(req.getPhone());
        user.setDob(req.getDob());
        user.setAddressLine1(req.getAddressLine1());
        user.setAddressLine2(req.getAddressLine2());
        user.setCity(req.getCity());
        user.setState(req.getState());
        user.setPostalCode(req.getPostalCode());
        user.setCountry(req.getCountry());

        repo.save(user);
        
        String token = jwtService.generateToken(user);

        return ResponseEntity.ok(new AuthResponse(token));
    }


    
    @PostMapping("/login")
    public ResponseEntity<?> login(
            @Valid @RequestBody LoginRequest req) {

        User user = repo.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!encoder.matches(req.getPassword(), user.getPassword())) {
            return ResponseEntity.status(401).body("Invalid credentials");
        }

        String token = jwtService.generateToken(user);

        // ✅ CORRECTION:
        // Using AuthResponse DTO instead of returning raw string
        return ResponseEntity.ok(new AuthResponse(token));
    }
    
    

    
}


