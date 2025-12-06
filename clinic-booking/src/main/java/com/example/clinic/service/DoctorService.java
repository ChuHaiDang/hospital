package com.example.clinic.service;

import com.example.clinic.dto.DoctorDto;

import java.util.List;

public interface DoctorService {
    List<DoctorDto> getAll();
    DoctorDto getById(Long id);
    DoctorDto create(DoctorDto dto);
    DoctorDto update(Long id, DoctorDto dto);
    void delete(Long id);
    List<DoctorDto> getByDepartment(Long departmentId);
    void deleteByUserId(Long id);
}
