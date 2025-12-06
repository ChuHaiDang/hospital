package com.example.clinic.dto;

import com.example.clinic.model.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DoctorDto {
    private Long id;
    private String fullName;
    private String phone;
    private String email;
    private Integer maxPatientsPerDay;
    private String trainingProcess;
    private String description;
    private BigDecimal basePrice;
    private Long departmentId;
    private String departmentName;
    private Long userId;
}
