package com.apiIntegration.service;

import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@Service
public class OtpService {

    @Value("${twilio.phoneNumber}")
    private String twilioPhoneNumber;

    // Temporary storage for OTPs (In production, use Redis/DB)
    private final Map<String, String> otpStorage = new HashMap<>();

    public String generateOtp() {
        return String.valueOf(100000 + new Random().nextInt(900000)); // 6-digit OTP
    }

    public String sendOtp(String userPhoneNumber) {
        String otp = generateOtp();

        // Save OTP for later verification
        otpStorage.put(userPhoneNumber, otp);

        // Send OTP via Twilio
        Message message = Message.creator(
                new PhoneNumber(userPhoneNumber), // To
                new PhoneNumber(twilioPhoneNumber), // From
                "Your OTP is: " + otp
        ).create();

        return message.getSid();
    }

    public boolean verifyOtp(String userPhoneNumber, String otp) {
        String storedOtp = otpStorage.get(userPhoneNumber);
        if (storedOtp != null && storedOtp.equals(otp)) {
            otpStorage.remove(userPhoneNumber); // OTP is single-use
            return true;
        }
        return false;
    }
}
