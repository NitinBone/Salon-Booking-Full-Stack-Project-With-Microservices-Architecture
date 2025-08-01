package com.nb.controller;

import com.nb.payload.dto.AuthResponse;
import com.nb.payload.dto.LoginDto;
import com.nb.payload.dto.SignupDto;
import com.nb.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signupHandler(
            @RequestBody SignupDto req) throws Exception {

        System.out.println("0");

        AuthResponse response=authService.signUp(req);
        System.out.println("signup dto "+req);
        return ResponseEntity.ok(response);

    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @RequestBody LoginDto req
    )throws Exception{

        AuthResponse response = authService.login(req.getEmail(), req.getPassword());
        return ResponseEntity.ok(response);
    }


    @GetMapping("/access-token/refresh-token/{refreshToken}")
    public ResponseEntity<AuthResponse> getAccessToken(
            @PathVariable String refreshToken
    )throws Exception{

        AuthResponse response = authService.getAccessTokenFromRefreshToken(refreshToken);
        return ResponseEntity.ok(response);
    }


}
