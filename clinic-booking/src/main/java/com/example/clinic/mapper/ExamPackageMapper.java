package com.example.clinic.mapper;

import com.example.clinic.dto.ExamPackageDto;
import com.example.clinic.model.Department;
import com.example.clinic.model.ExamPackage;

public class ExamPackageMapper {

    public static ExamPackageDto toDto(ExamPackage entity) {
        if (entity == null) return null;
        ExamPackageDto dto = new ExamPackageDto();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setDescription(entity.getDescription());
        dto.setPrice(entity.getPrice());
        dto.setScheduleDescription(entity.getScheduleDescription());
        if (entity.getDepartment() != null) {
            dto.setDepartmentId(entity.getDepartment().getId());
            dto.setDepartmentName(entity.getDepartment().getName());
        }
        return dto;
    }

    public static ExamPackage toEntity(ExamPackageDto dto, Department department) {
        if (dto == null) return null;
        return ExamPackage.builder()
            .id(dto.getId())
            .name(dto.getName())
            .description(dto.getDescription())
            .price(dto.getPrice())
            .scheduleDescription(dto.getScheduleDescription())
            .department(department)
            .build();
    }
}
