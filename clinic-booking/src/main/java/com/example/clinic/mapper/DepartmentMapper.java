package com.example.clinic.mapper;

import com.example.clinic.dto.DepartmentDto;
import com.example.clinic.model.Department;

public class DepartmentMapper {

    public static DepartmentDto toDto(Department entity) {
        if (entity == null) return null;
        DepartmentDto dto = new DepartmentDto();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setDescription(entity.getDescription());
        dto.setImageUrl(entity.getImageUrl());
        return dto;
    }

    public static Department toEntity(DepartmentDto dto) {
        if (dto == null) return null;
        return Department.builder()
            .id(dto.getId())
            .name(dto.getName())
            .description(dto.getDescription())
            .imageUrl(dto.getImageUrl())
            .build();
    }
}
