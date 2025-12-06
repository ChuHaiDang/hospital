package com.example.clinic.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ExamPackageDto {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private String scheduleDescription;
    private Long departmentId;
    private String departmentName;
}
