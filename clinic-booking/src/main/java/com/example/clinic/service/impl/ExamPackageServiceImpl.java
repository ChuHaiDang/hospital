package com.example.clinic.service.impl;

import com.example.clinic.dto.ExamPackageDto;
import com.example.clinic.mapper.ExamPackageMapper;
import com.example.clinic.model.Department;
import com.example.clinic.model.ExamPackage;
import com.example.clinic.repository.DepartmentRepository;
import com.example.clinic.repository.ExamPackageRepository;
import com.example.clinic.service.ExamPackageService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ExamPackageServiceImpl implements ExamPackageService {

    private final ExamPackageRepository examPackageRepository;
    private final DepartmentRepository departmentRepository;

    public ExamPackageServiceImpl(ExamPackageRepository examPackageRepository,
                                  DepartmentRepository departmentRepository) {
        this.examPackageRepository = examPackageRepository;
        this.departmentRepository = departmentRepository;
    }

    @Override
    public List<ExamPackageDto> getAll() {
        return examPackageRepository.findAll().stream()
            .map(ExamPackageMapper::toDto)
            .collect(Collectors.toList());
    }

    @Override
    public ExamPackageDto getById(Long id) {
        ExamPackage entity = examPackageRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy gói khám"));
        return ExamPackageMapper.toDto(entity);
    }

    @Override
    public ExamPackageDto create(ExamPackageDto dto) {
        Department dept = null;
        if (dto.getDepartmentId() != null) {
            dept = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy chuyên khoa"));
        }
        ExamPackage entity = ExamPackageMapper.toEntity(dto, dept);
        entity.setId(null);
        return ExamPackageMapper.toDto(examPackageRepository.save(entity));
    }

    @Override
    public ExamPackageDto update(Long id, ExamPackageDto dto) {
        ExamPackage existing = examPackageRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy gói khám"));
        Department dept = null;
        if (dto.getDepartmentId() != null) {
            dept = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy chuyên khoa"));
        }
        existing.setName(dto.getName());
        existing.setDescription(dto.getDescription());
        existing.setPrice(dto.getPrice());
        existing.setScheduleDescription(dto.getScheduleDescription());
        existing.setDepartment(dept);
        return ExamPackageMapper.toDto(examPackageRepository.save(existing));
    }

    @Override
    public void delete(Long id) {
        if (!examPackageRepository.existsById(id)) {
            throw new IllegalArgumentException("Không tìm thấy gói khám");
        }
        examPackageRepository.deleteById(id);
    }

    @Override
    public List<ExamPackageDto> getByDepartment(Long departmentId) {
        return examPackageRepository.findByDepartment_Id(departmentId).stream()
            .map(ExamPackageMapper::toDto)
            .collect(Collectors.toList());
    }
}
