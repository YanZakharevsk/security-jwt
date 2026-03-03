package com.example.sec.jwt_authentication.dto;

import lombok.Data;

@Data
public class JwtAuthenticationDto {
    private String token;

    private String refreshToken;
}
