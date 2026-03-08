package com.springsecurity.service;

import com.springsecurity.model.entity.JwtResponse;
import com.springsecurity.model.entity.LoginRequest;
import com.springsecurity.util.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final JwtUtil jwtUtil;

    private final AuthenticationManager authenticationManager;

    public UserService(JwtUtil jwtUtil,
                       AuthenticationManager authenticationManager) {
        this.jwtUtil = jwtUtil;
        this.authenticationManager = authenticationManager;
    }

    public JwtResponse generateToken(LoginRequest loginRequest) {
        Authentication authentication =
                authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));
        if(authentication.isAuthenticated()){
            String token = jwtUtil.generateToken(loginRequest.getUsername());
            JwtResponse jwtResponse = new JwtResponse();
            jwtResponse.setToken(token);
            return jwtResponse;
        }else{
            throw new RuntimeException("Token is not valid");
        }
    }
}
