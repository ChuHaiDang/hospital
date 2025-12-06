package com.example.clinic.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class MedicalRecordDto {
    private Long id;
    private Long patientId;
    private String patientName;
    private LocalDate visitDate;
    private String diagnosis;
    private String treatment;
    private String doctorNote;
    private String prescription;
}
