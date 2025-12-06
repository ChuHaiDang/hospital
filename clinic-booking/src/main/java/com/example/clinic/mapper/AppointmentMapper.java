package com.example.clinic.mapper;

import com.example.clinic.dto.AppointmentDto;
import com.example.clinic.model.Appointment;

public class AppointmentMapper {

    public static AppointmentDto toDto(Appointment entity) {
        if (entity == null) return null;
        AppointmentDto dto = new AppointmentDto();
        dto.setId(entity.getId());
        dto.setAppointmentDate(entity.getAppointmentDate());
        dto.setAppointmentTime(entity.getAppointmentTime());
        dto.setPaymentMethod(entity.getPaymentMethod());
        dto.setNote(entity.getNote());
        dto.setStatus(entity.getStatus());
        dto.setCreatedAt(entity.getCreatedAt());

        if (entity.getPatient() != null) {
            dto.setPatientId(entity.getPatient().getId());
            dto.setPatientName(entity.getPatient().getFullName());
            dto.setPatientPhone(entity.getPatient().getPhone());
        }
        if (entity.getDoctor() != null) {
            dto.setDoctorId(entity.getDoctor().getId());
            dto.setDoctorName(entity.getDoctor().getFullName());
        }
        if (entity.getExamPackage() != null) {
            dto.setExamPackageId(entity.getExamPackage().getId());
            dto.setExamPackageName(entity.getExamPackage().getName());
        }
        return dto;
    }
}
