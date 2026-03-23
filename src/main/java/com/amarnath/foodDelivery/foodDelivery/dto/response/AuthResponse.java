// dto/response/AuthResponse.java
package com.amarnath.foodDelivery.foodDelivery.dto.response;

import com.amarnath.foodDelivery.foodDelivery.common.enums.UserRole;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {

    private Long userId;
    private String fullName;
    private String email;
    private String phone;
    private UserRole role;
    private String token;           // JWT token
    private String tokenType;       // always "Bearer"
}