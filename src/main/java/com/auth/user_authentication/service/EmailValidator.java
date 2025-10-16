package com.auth.user_authentication.service;

import org.springframework.stereotype.Service;

@Service
public class EmailValidator {
    public boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }
}
