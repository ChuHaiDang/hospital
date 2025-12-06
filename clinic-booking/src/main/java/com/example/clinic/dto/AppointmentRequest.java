package com.example.clinic.dto;

import com.example.clinic.model.enums.PaymentMethod;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AppointmentRequest {

    @NotNull
    private Long patientId;

    @NotNull
    private Long doctorId;

    @NotNull
    private Long examPackageId;

    @NotNull
    private String appointmentDate; // yyyy-MM-dd

    @NotNull
    private String appointmentTime; // HH:mm:ss

    @NotNull
    private PaymentMethod paymentMethod;

    private String note;
}
