//package com.getItdone.service;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.getItdone.dto.JwtResponse;
//import com.getItdone.dto.OtpVerifyRequest;
//import com.getItdone.repository.UserRepository;
//
//@Service
//public class AuthServiceImpl  implements AuthService{
//	
//	@Autowired private UserRepository userRepo;
//    @Autowired private PasswordEncoder encoder;
//    @Autowired private AuthenticationManager authManager;
//    @Autowired private JwtUtils jwtUtils;
//    @Autowired private OtpService otpService;
//    
//    @Override
//    public JwtResponse loginWithEmail(LoginRequest request) {
//        Authentication auth = authManager.authenticate(
//            new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
//        );
//        UserDetails userDetails = (UserDetails) auth.getPrincipal();
//        String token = jwtUtils.generateToken(userDetails);
//        User user = userRepo.findByEmail(request.getEmail()).orElseThrow();
//        return new JwtResponse(token, user.getEmail(), user.getRole().name());
//    }
//    @Override
//    public void sendOtp(OtpRequest request) {
//        if (!userRepo.existsByMobile(request.getMobile())) {
//            throw new RuntimeException("Mobile not registered");
//        }
//        otpService.sendOtp(request.getMobile());
//    }
//    @Override
//    public JwtResponse verifyOtp(OtpVerifyRequest request) {
//        if (!otpService.verifyOtp(request.getMobile(), request.getOtp())) {
//            throw new RuntimeException("Invalid OTP");
//        }
//        User user = userRepo.findByMobile(request.getMobile()).orElseThrow();
//        user.setMobileVerified(true);
//        userRepo.save(user);
//        otpService.clearOtp(request.getMobile());
//        String token = jwtUtils.generateToken(new org.springframework.security.core.userdetails.User(
//            user.getEmail(), "", List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole()))
//        ));
//        return new JwtResponse(token, user.getEmail(), user.getRole().name());
//    }
//
//}
