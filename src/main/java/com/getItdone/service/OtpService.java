package com.getItdone.service;

import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

@Service
public interface OtpService {
	void sendOtp(String mobile);
    boolean verifyOtp(String mobile, String otp);
    void clearOtp(String mobile);
}
