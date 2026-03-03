package com.example.sec.jwt_authentication.dto;

import lombok.Data;

@Data
public class UserCredentialsDto {
    private String email;

    private String password;
}
