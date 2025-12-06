package com.example.clinic.dto;

import com.example.clinic.model.enums.RoleName;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AccountRequest {

    private Long id;

    @NotBlank
    private String fullName;

    @NotBlank
    @Email
    private String email;

    // Khi tạo mới bắt buộc, khi update có thể để trống
    private String password;

    private String phone;

    private String address;

    @NotNull
    private RoleName role;
}
