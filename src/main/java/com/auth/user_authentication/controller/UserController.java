package com.auth.user_authentication.controller;

import com.auth.user_authentication.dto.UserLoginRequest;
import com.auth.user_authentication.dto.UserRegisterRequest;
import com.auth.user_authentication.entity.User;
import com.auth.user_authentication.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
@AllArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody UserRegisterRequest requestInput) {
        userService.signUp(requestInput);
        return ResponseEntity.ok("User registered successfully");
    }

    @PostMapping("/verify")
    public ResponseEntity<String> verifyUser(@RequestParam("verificationCode") String verificationCode) {
        userService.verifyUser(verificationCode);
        return ResponseEntity.ok("User verified successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody UserLoginRequest requestInput) {
        String token = userService.login(requestInput);
        Map<String, String> response= new HashMap<>();
        response.put("token", token);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/resend")
    public ResponseEntity<String> resendVerificationCode(@RequestParam("email") String email) {
        userService.resendVerificationCode(email);
        return ResponseEntity.ok("Verification code sent successfully");
    }

    @GetMapping("/profile")
    public ResponseEntity<User> authenticatedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User currentUser = (User) authentication.getPrincipal();
        return ResponseEntity.ok(currentUser);
    }
}