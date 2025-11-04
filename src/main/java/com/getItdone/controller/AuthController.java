//package com.getItdone.controller;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.getItdone.dto.JwtResponse;
//import com.getItdone.dto.LoginRequest;
//import com.getItdone.dto.OtpRequest;
//import com.getItdone.dto.SignupRequest;
//import com.getItdone.service.AuthService;
//
//@RestController
//@RequestMapping("/api/auth")
//p@RestController
//@RequestMapping("/api/auth")
//public class AuthController {
//    @Autowired private AuthService authService;
//
//    @PostMapping("/login/email")
//    public ResponseEntity<JwtResponse> loginWithEmail(@RequestBody LoginRequest request) {
//        return ResponseEntity.ok(authService.loginWithEmail(request));
//    }
//
//    @PostMapping("/login/mobile/send-otp")
//    public ResponseEntity<String> sendOtp(@RequestBody OtpRequest request) {
//        authService.sendOtp(request);
//        return ResponseEntity.ok("OTP sent successfully");
//    }
//
//    @PostMapping("/login/mobile/verify-otp")
//    public ResponseEntity<JwtResponse> verifyOtp(@RequestBody OtpVerifyRequest request) {
//        return ResponseEntity.ok(authService.verifyOtp(request));
//    }
//}
//
