package com.example.football_sales.auth.service;

import com.example.football_sales.auth.dto.AuthResponse;
import com.example.football_sales.auth.dto.LoginRequest;
import com.example.football_sales.auth.dto.RegisterRequest;
import com.example.football_sales.common.exception.BusinessException;
import com.example.football_sales.config.security.JwtUtil;
import com.example.football_sales.user.entity.User;
import com.example.football_sales.user.service.UserService;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil; // will be in config.security
    @SuppressWarnings("unused")
    private final PasswordEncoder passwordEncoder;

    public AuthResponse register(RegisterRequest request) {

        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .dateOfBirth(request.getDateOfBirth())
                .email(request.getEmail())
                .password(request.getPassword()) // encoded in UserService
                .cin(request.getCin())
                .build();

        User savedUser = userService.createUser(user);

        String token = jwtUtil.generateToken(savedUser.getEmail());

        return new AuthResponse(token);
    }

    public AuthResponse login(LoginRequest request) {

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getEmail(),
                            request.getPassword()
                    )
            );
        } catch (Exception ex) {
            throw new BusinessException("Invalid email or password");
        }

        String token = jwtUtil.generateToken(request.getEmail());

        return new AuthResponse(token);
    }
}
