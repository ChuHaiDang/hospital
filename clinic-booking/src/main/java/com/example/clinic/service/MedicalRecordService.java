package com.example.clinic.service;

import com.example.clinic.dto.MedicalRecordDto;

import java.util.List;

public interface MedicalRecordService {
    MedicalRecordDto create(MedicalRecordDto dto);
    List<MedicalRecordDto> getByPatient(Long patientId);
}
