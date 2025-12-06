package com.example.clinic.mapper;

import com.example.clinic.dto.DoctorDto;
import com.example.clinic.model.Department;
import com.example.clinic.model.Doctor;

public class DoctorMapper {

    public static DoctorDto toDto(Doctor entity) {
        if (entity == null) return null;
        DoctorDto dto = new DoctorDto();
        dto.setId(entity.getId());
        dto.setFullName(entity.getFullName());
        dto.setPhone(entity.getPhone());
        dto.setEmail(entity.getEmail());
        dto.setMaxPatientsPerDay(entity.getMaxPatientsPerDay());
        dto.setTrainingProcess(entity.getTrainingProcess());
        dto.setDescription(entity.getDescription());
        dto.setBasePrice(entity.getBasePrice());
        if (entity.getDepartment() != null) {
            dto.setDepartmentId(entity.getDepartment().getId());
            dto.setDepartmentName(entity.getDepartment().getName());
        }
        return dto;
    }

    public static Doctor toEntity(DoctorDto dto, Department department) {
        if (dto == null) return null;
        return Doctor.builder()
            .id(dto.getId())
            .fullName(dto.getFullName())
            .phone(dto.getPhone())
            .email(dto.getEmail())
            .maxPatientsPerDay(dto.getMaxPatientsPerDay())
            .trainingProcess(dto.getTrainingProcess())
            .description(dto.getDescription())
            .basePrice(dto.getBasePrice())
            .department(department)
            .userId(dto.getUserId())
            .build();
    }
}
