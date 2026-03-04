package com.example.sec.jwt_authentication.service;

import com.example.sec.jwt_authentication.dto.JwtAuthenticationDto;
import com.example.sec.jwt_authentication.dto.RefreshTokenDto;
import com.example.sec.jwt_authentication.dto.UserCredentialsDto;
import com.example.sec.jwt_authentication.dto.UserDto;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.security.core.AuthenticationException;

public interface UserService {
    JwtAuthenticationDto singIn(UserCredentialsDto userCredentialsDto) throws AuthenticationException;
    JwtAuthenticationDto refreshToken(RefreshTokenDto refreshTokenDto) throws Exception;
    UserDto getUserById(String id) throws ChangeSetPersister.NotFoundException;
    UserDto getUserByEmail(String email) throws ChangeSetPersister.NotFoundException;
    String addUser(UserDto user);
}
