package com.example.clinic.dto;

import com.example.clinic.model.enums.RoleName;
import lombok.Data;

@Data
public class UserDto {
    private Long id;
    private String fullName;
    private String email;
    private String phone;
    private String address;
    private RoleName role;
}
