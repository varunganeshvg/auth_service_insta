package com.authservice.insta.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.authservice.insta.dto.OtpSendRequest;
import com.authservice.insta.dto.OtpVerifyRequest;
import com.authservice.insta.service.OtpService;

@RestController
@RequestMapping("/auth/otp")
public class OtpController {

    private final OtpService otpService;

    // Constructor injection
    public OtpController(OtpService otpService) {
        this.otpService = otpService;
    }

    @PostMapping("/send")
    public String sendOtp(@RequestBody OtpSendRequest request) {

        String otp = otpService.generateAndSaveOtp(
                request.getIdentifier()
        );

        // Temporary response (for learning/testing)
        return "OTP sent successfully. OTP = " + otp;
    }
    @PostMapping("/verify")
    public String verifyOtp(@RequestBody OtpVerifyRequest request) {

        otpService.verifyOtp(
                request.getIdentifier(),
                request.getOtp()
        );

        return "OTP verified successfully";
    }
}
