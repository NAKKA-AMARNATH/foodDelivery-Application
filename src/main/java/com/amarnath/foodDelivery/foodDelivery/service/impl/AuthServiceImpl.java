// service/impl/AuthServiceImpl.java
package com.amarnath.foodDelivery.foodDelivery.service.impl;

import com.amarnath.foodDelivery.foodDelivery.common.exception.BusinessException;
import com.amarnath.foodDelivery.foodDelivery.dto.request.LoginRequest;
import com.amarnath.foodDelivery.foodDelivery.dto.request.RegisterRequest;
import com.amarnath.foodDelivery.foodDelivery.dto.response.AuthResponse;
import com.amarnath.foodDelivery.foodDelivery.entity.User;
import com.amarnath.foodDelivery.foodDelivery.repository.UserRepository;
import com.amarnath.foodDelivery.foodDelivery.service.AuthService;
import com.amarnath.foodDelivery.foodDelivery.service.JwtService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    // ─── Register ──────────────────────────────────────────────────
    @Override
    public AuthResponse register(RegisterRequest request) {

        // 1. Check duplicate email
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException(
                    "Email already registered: " + request.getEmail());
        }

        // 2. Check duplicate phone
        if (userRepository.existsByPhone(request.getPhone())) {
            throw new BusinessException(
                    "Phone number already registered: " + request.getPhone());
        }

        // 3. Build and save user
        User user = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail().toLowerCase().trim())
                .password(passwordEncoder.encode(request.getPassword()))
                .phone(request.getPhone())
                .role(request.getRole())
                .isActive(true)
                .build();

        User savedUser = userRepository.save(user);
        log.info("New user registered: {} with role: {}",
                savedUser.getEmail(), savedUser.getRole());

        // 4. Generate JWT token
        String token = jwtService.generateToken(savedUser);

        // 5. Return response
        return buildAuthResponse(savedUser, token);
    }

    // ─── Login ─────────────────────────────────────────────────────
    @Override
    public AuthResponse login(LoginRequest request) {

        // 1. Authenticate — throws BadCredentialsException if wrong
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        // 2. Load user from DB
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new BusinessException("User not found"));

        // 3. Generate new token
        String token = jwtService.generateToken(user);
        log.info("User logged in: {}", user.getEmail());

        // 4. Return response
        return buildAuthResponse(user, token);
    }

    // ─── Private helper ────────────────────────────────────────────
    private AuthResponse buildAuthResponse(User user, String token) {
        return AuthResponse.builder()
                .userId(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .role(user.getRole())
                .token(token)
                .tokenType("Bearer")
                .build();
    }
}