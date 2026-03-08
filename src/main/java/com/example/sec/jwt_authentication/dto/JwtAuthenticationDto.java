package com.example.sec.jwt_authentication.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class JwtAuthenticationDto {
    private String token;

    private String refreshToken;
}
