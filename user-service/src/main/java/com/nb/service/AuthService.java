package com.nb.service;

import com.nb.payload.dto.AuthResponse;
import com.nb.payload.dto.SignupDto;

public interface AuthService {
    AuthResponse login(String username,String password) throws Exception;
    AuthResponse signUp(SignupDto req) throws Exception;
    AuthResponse getAccessTokenFromRefreshToken(String refreshToken) throws Exception;
}
