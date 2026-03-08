package com.example.sec.jwt_authentication.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {
    String userId;
    String firstName;
    String lastName;
    String email;
    String password;
}
