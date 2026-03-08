package com.example.sec.jwt_authentication.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserCredentialsDto {
    private String email;

    private String password;
}
