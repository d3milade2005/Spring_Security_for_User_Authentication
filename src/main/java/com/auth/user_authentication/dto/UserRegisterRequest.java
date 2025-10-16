package com.auth.user_authentication.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRegisterRequest {
    private String firstName;
    private String lastName;
    private String email;
    private String password;
}
