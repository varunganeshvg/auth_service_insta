package com.authservice.insta.service;

import java.time.LocalDateTime;
import java.util.Random;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.authservice.insta.entity.OtpRequest;
import com.authservice.insta.repository.OtpRequestRepository;

@Service
public class OtpService {

    private final OtpRequestRepository otpRequestRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    // Constructor (Spring will inject dependencies)
    public OtpService(OtpRequestRepository otpRequestRepository) {
        this.otpRequestRepository = otpRequestRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    // This is the function you were confused about
    public String generateAndSaveOtp(String identifier) {

        // 1️⃣ Generate random 6-digit OTP
        int otp = 100000 + new Random().nextInt(900000);
        String otpString = String.valueOf(otp);

        // 2️⃣ Hash the OTP
        String hashedOtp = passwordEncoder.encode(otpString);

        // 3️⃣ Create OTP entity object
        OtpRequest otpRequest = new OtpRequest();
        otpRequest.setIdetifier(identifier);
        otpRequest.setOtp_hash(hashedOtp);
        otpRequest.setUsed(false);
        otpRequest.setCreatedat(LocalDateTime.now());
        otpRequest.setExpiresat(LocalDateTime.now().plusMinutes(5));

        // 4️⃣ Save to database
        otpRequestRepository.save(otpRequest);

        // 5️⃣ Return OTP (TEMPORARY – only for testing)
        return otpString;
    }
    
    public boolean verifyOtp(String identifier, String otp) {

        OtpRequest otpRequest = otpRequestRepository
                .findTopByIdentifierOrderByCreatedatDesc(identifier)
                .orElseThrow(() -> new RuntimeException("OTP not found"));

        // 1️⃣ Check if already used
        if (otpRequest.isUsed()) {
            throw new RuntimeException("OTP already used");
        }

        // 2️⃣ Check expiry
        if (otpRequest.getExpiresat().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("OTP expired");
        }

        // 3️⃣ Check OTP match
        boolean matches = passwordEncoder.matches(
                otp,
                otpRequest.getOtp_hash()
        );

        if (!matches) {
            throw new RuntimeException("Invalid OTP");
        }

        // 4️⃣ Mark OTP as used
        otpRequest.setUsed(true);
        otpRequestRepository.save(otpRequest);

        return true;
    }
}