package com.example.clinic.dto;

import com.example.clinic.model.enums.RoleName;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuthResponse {
    private Long id;
    private String fullName;
    private String email;
    private String phone;
    private String address;
    private RoleName role;
    private String token;
}
