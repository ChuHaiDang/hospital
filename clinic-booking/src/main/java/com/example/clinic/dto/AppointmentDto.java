package com.example.clinic.dto;

import com.example.clinic.model.enums.AppointmentStatus;
import com.example.clinic.model.enums.PaymentMethod;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
public class AppointmentDto {
    private Long id;
    private LocalDate appointmentDate;
    private LocalTime appointmentTime;
    private PaymentMethod paymentMethod;
    private String note;
    private AppointmentStatus status;
    private LocalDateTime createdAt;

    private Long patientId;
    private String patientName;
    private String patientPhone;

    private Long doctorId;
    private String doctorName;

    private Long examPackageId;
    private String examPackageName;
}
