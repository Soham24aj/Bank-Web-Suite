package com.bank.service;



import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class Msg91SmsService {

    @Value("${msg91.authkey}")
    private String authKey;

    @Value("${msg91.sender}")
    private String sender;

    public void sendOtp(String mobile, String otp) {

        String url =
            "https://api.msg91.com/api/v5/otp?mobile=91" + mobile +
            "&otp=" + otp;

        HttpHeaders headers = new HttpHeaders();
        headers.set("authkey", authKey);

        RestTemplate rt = new RestTemplate();
        rt.exchange(url, HttpMethod.GET,
                new HttpEntity<>(headers), String.class);
    }
}

