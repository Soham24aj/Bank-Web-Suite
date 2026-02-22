package com.bank.config;

import com.bank.security.JwtAuthFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.*;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private JwtAuthFilter jwtAuthFilter;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .sessionManagement(sm ->
                    sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth
            		
            		.requestMatchers("/auth/**").permitAll()
            		
            		.requestMatchers("/data/users").hasRole("USER")
//            		.requestMatchers("/data/kycusers").hasRole("MANAGER")
            		.requestMatchers("/kyc/**").hasRole("USER")
             .requestMatchers("/review/**").hasRole("MANAGER")
             .requestMatchers("/accounts/my").hasRole("USER")
             .requestMatchers("/accounts/approve/**").hasRole("MANAGER")
                .requestMatchers("/accounts/pending").hasRole("MANAGER")
                .requestMatchers("correct/**").hasRole("Manager")
                
                .anyRequest().authenticated()
            )
            .addFilterBefore(jwtAuthFilter,
                    UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
