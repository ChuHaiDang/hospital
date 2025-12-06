package com.example.clinic.service.impl;

import com.example.clinic.dto.MedicalRecordDto;
import com.example.clinic.mapper.MedicalRecordMapper;
import com.example.clinic.model.MedicalRecord;
import com.example.clinic.model.User;
import com.example.clinic.repository.MedicalRecordRepository;
import com.example.clinic.repository.UserRepository;
import com.example.clinic.service.MedicalRecordService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class MedicalRecordServiceImpl implements MedicalRecordService {

    private final MedicalRecordRepository medicalRecordRepository;
    private final UserRepository userRepository;

    public MedicalRecordServiceImpl(MedicalRecordRepository medicalRecordRepository,
                                    UserRepository userRepository) {
        this.medicalRecordRepository = medicalRecordRepository;
        this.userRepository = userRepository;
    }

    @Override
    public MedicalRecordDto create(MedicalRecordDto dto) {
        User patient = userRepository.findById(dto.getPatientId())
            .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy bệnh nhân"));
        MedicalRecord entity = MedicalRecordMapper.toEntity(dto, patient);
        entity.setId(null);
        return MedicalRecordMapper.toDto(medicalRecordRepository.save(entity));
    }

    @Override
    public List<MedicalRecordDto> getByPatient(Long patientId) {
        return medicalRecordRepository.findByPatient_IdOrderByVisitDateDesc(patientId).stream()
            .map(MedicalRecordMapper::toDto)
            .collect(Collectors.toList());
    }
}
