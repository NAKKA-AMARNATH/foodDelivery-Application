// service/AuthService.java
package com.amarnath.foodDelivery.foodDelivery.service;

import com.amarnath.foodDelivery.foodDelivery.dto.request.LoginRequest;
import com.amarnath.foodDelivery.foodDelivery.dto.request.RegisterRequest;
import com.amarnath.foodDelivery.foodDelivery.dto.response.AuthResponse;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}