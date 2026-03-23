// controller/AuthController.java
package com.amarnath.foodDelivery.foodDelivery.controller;

import com.amarnath.foodDelivery.foodDelivery.common.response.ApiResponse;
import com.amarnath.foodDelivery.foodDelivery.dto.request.LoginRequest;
import com.amarnath.foodDelivery.foodDelivery.dto.request.RegisterRequest;
import com.amarnath.foodDelivery.foodDelivery.dto.response.AuthResponse;
import com.amarnath.foodDelivery.foodDelivery.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    // ─── POST /api/auth/register ───────────────────────────────────
    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AuthResponse>> register(
            @Valid @RequestBody RegisterRequest request) {

        AuthResponse response = authService.register(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(
                        "User registered successfully", response));
    }

    // ─── POST /api/auth/login ──────────────────────────────────────
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(
            @Valid @RequestBody LoginRequest request) {

        AuthResponse response = authService.login(request);
        return ResponseEntity
                .ok(ApiResponse.success(
                        "Login successful", response));
    }
}