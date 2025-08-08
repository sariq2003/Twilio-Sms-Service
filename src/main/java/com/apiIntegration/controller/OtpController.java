package com.apiIntegration.controller;


import com.apiIntegration.service.OtpService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/otp")
public class OtpController {

    private final OtpService otpService;

    public OtpController(OtpService otpService) {
        this.otpService = otpService;
    }

    @PostMapping("/send")
    public ResponseEntity<String> sendOtp(@RequestParam String phoneNumber) {
        String sid = otpService.sendOtp(phoneNumber);
        return ResponseEntity.ok("OTP sent successfully. SID: " + sid);
    }

    @PostMapping("/verify")
    public ResponseEntity<String> verifyOtp(@RequestParam String phoneNumber, @RequestParam String otp) {
        boolean isValid = otpService.verifyOtp(phoneNumber, otp);
        if (isValid) {
            return ResponseEntity.ok("✅ OTP verified successfully!");
        } else {
            return ResponseEntity.badRequest().body("❌ Invalid or expired OTP.");
        }
    }
}
