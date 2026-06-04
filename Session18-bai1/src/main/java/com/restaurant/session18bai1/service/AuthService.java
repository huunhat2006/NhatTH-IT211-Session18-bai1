package com.restaurant.session18bai1.service;

import com.restaurant.session18bai1.dto.request.LoginRequest;
import com.restaurant.session18bai1.dto.request.RegisterRequest;
import com.restaurant.session18bai1.dto.response.AuthResponse;
import com.restaurant.session18bai1.entity.User;
import com.restaurant.session18bai1.repository.UserRepository;
import com.restaurant.session18bai1.security.jwt.JwtProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtProvider jwtProvider;

    public void register(RegisterRequest request){

        if(userRepository.existsByEmail(request.getEmail())){
            throw new RuntimeException("Email already exists");
        }

        User user = User.builder()
                .phone(request.getPhone())
                .email(request.getEmail())
                .password(
                        passwordEncoder.encode(request.getPassword())
                )
                .role("ROLE_USER")
                .build();

        userRepository.save(user);
    }

    public AuthResponse login(LoginRequest request){

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        String accessToken =
                jwtProvider.generateToken(request.getEmail());

        String refreshToken =
                jwtProvider.generateToken(request.getEmail());

        return new AuthResponse(
                accessToken,
                refreshToken
        );
    }
}