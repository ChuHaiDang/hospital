package com.example.clinic.mapper;

import com.example.clinic.dto.MedicalRecordDto;
import com.example.clinic.model.MedicalRecord;
import com.example.clinic.model.User;

public class MedicalRecordMapper {

    public static MedicalRecordDto toDto(MedicalRecord entity) {
        if (entity == null) return null;
        MedicalRecordDto dto = new MedicalRecordDto();
        dto.setId(entity.getId());
        dto.setVisitDate(entity.getVisitDate());
        dto.setDiagnosis(entity.getDiagnosis());
        dto.setTreatment(entity.getTreatment());
        dto.setDoctorNote(entity.getDoctorNote());
        dto.setPrescription(entity.getPrescription());
        if (entity.getPatient() != null) {
            dto.setPatientId(entity.getPatient().getId());
            dto.setPatientName(entity.getPatient().getFullName());
        }
        return dto;
    }

    public static MedicalRecord toEntity(MedicalRecordDto dto, User patient) {
        if (dto == null) return null;
        return MedicalRecord.builder()
            .id(dto.getId())
            .patient(patient)
            .visitDate(dto.getVisitDate())
            .diagnosis(dto.getDiagnosis())
            .treatment(dto.getTreatment())
            .doctorNote(dto.getDoctorNote())
            .prescription(dto.getPrescription())
            .build();
    }
}
