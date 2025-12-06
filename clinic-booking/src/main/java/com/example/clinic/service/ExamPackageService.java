package com.example.clinic.service;

import com.example.clinic.dto.ExamPackageDto;

import java.util.List;

public interface ExamPackageService {
    List<ExamPackageDto> getAll();
    ExamPackageDto getById(Long id);
    ExamPackageDto create(ExamPackageDto dto);
    ExamPackageDto update(Long id, ExamPackageDto dto);
    void delete(Long id);
    List<ExamPackageDto> getByDepartment(Long departmentId);
}
