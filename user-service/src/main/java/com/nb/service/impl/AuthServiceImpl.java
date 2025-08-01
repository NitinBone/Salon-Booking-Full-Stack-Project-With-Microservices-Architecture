package com.nb.service.impl;

import com.nb.modal.User;
import com.nb.payload.dto.AuthResponse;
import com.nb.payload.dto.SignupDto;
import com.nb.payload.dto.TokenResponse;
import com.nb.repository.UserRepository;
import com.nb.service.AuthService;
import com.nb.service.KeycloakService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    public final UserRepository userRepository;
    private final KeycloakService keycloakService;

    @Override
    public AuthResponse login(String username, String password) throws Exception {

        TokenResponse tokenResponse=keycloakService.getAdminAccessToken(
                username,
                password,
                "password",
                null
        );

        AuthResponse response = new AuthResponse();
        response.setTitle("Welcome Back " + username);
        response.setMessage("login success");
        response.setJwt(tokenResponse.getAccessToken());
        response.setRefresh_token(tokenResponse.getRefreshToken());
        return response;
    }

    @Override
    public AuthResponse signUp(SignupDto req) throws Exception {
        System.out.println("6");
        keycloakService.createUser(req);
        System.out.println("2");

        User createdUser = new User();
        createdUser.setEmail(req.getEmail());
        createdUser.setCreateAt(LocalDateTime.now());
//        createdUser.setPhone(req.getPhone());
        createdUser.setPassword(req.getPassword());
        createdUser.setRole(req.getRole());
        createdUser.setFullName(req.getFirstName()+req.getLastName());
        createdUser.setUsername(req.getUsername());
        userRepository.save(createdUser);

        TokenResponse tokenResponse= keycloakService.getAdminAccessToken(
                req.getUsername(),
                req.getPassword(),
                "password",
                null
        );

        AuthResponse authResponse=new AuthResponse();
        AuthResponse response = new AuthResponse();
        response.setTitle("Welcome " + createdUser.getEmail());
        response.setMessage("Register success");
        response.setJwt(tokenResponse.getAccessToken());
        response.setRefresh_token(tokenResponse.getRefreshToken());
        return response;


    }

    @Override
    public AuthResponse getAccessTokenFromRefreshToken(String refreshToken) throws Exception {
        TokenResponse tokenResponse= keycloakService.getAdminAccessToken(
                null,
                null,
                "refresh_token",
                refreshToken
        );
        AuthResponse response = new AuthResponse();

        response.setMessage("Access token received");
        response.setJwt(tokenResponse.getAccessToken());
        response.setRefresh_token(tokenResponse.getRefreshToken());
        return response;
    }
    }

