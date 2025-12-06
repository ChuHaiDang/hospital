package com.example.clinic.service;

import com.example.clinic.dto.AppointmentDto;
import com.example.clinic.dto.AppointmentRequest;
import com.example.clinic.model.enums.AppointmentStatus;

import java.util.List;

public interface AppointmentService {
    AppointmentDto create(AppointmentRequest request);
    List<AppointmentDto> getHistoryByPatient(Long patientId);
    List<AppointmentDto> getScheduleForDoctorToday(Long doctorId);
    List<AppointmentDto> getAllScheduleForDoctor(Long doctorId);
    AppointmentDto updateStatus(Long appointmentId, AppointmentStatus status);
}
