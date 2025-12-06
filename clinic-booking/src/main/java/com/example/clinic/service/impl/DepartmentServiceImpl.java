package com.example.clinic.service.impl;

import com.example.clinic.dto.DepartmentDto;
import com.example.clinic.mapper.DepartmentMapper;
import com.example.clinic.model.Department;
import com.example.clinic.repository.DepartmentRepository;
import com.example.clinic.service.DepartmentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentServiceImpl(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    @Override
    public List<DepartmentDto> getAll() {
        return departmentRepository.findAll().stream()
            .map(DepartmentMapper::toDto)
            .collect(Collectors.toList());
    }

    @Override
    public DepartmentDto getById(Long id) {
        Department dept = departmentRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy chuyên khoa"));
        return DepartmentMapper.toDto(dept);
    }

    @Override
    public DepartmentDto create(DepartmentDto dto) {
        Department entity = DepartmentMapper.toEntity(dto);
        entity.setId(null);
        return DepartmentMapper.toDto(departmentRepository.save(entity));
    }

    @Override
    public DepartmentDto update(Long id, DepartmentDto dto) {
        Department existing = departmentRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy chuyên khoa"));
        existing.setName(dto.getName());
        existing.setDescription(dto.getDescription());
        existing.setImageUrl(dto.getImageUrl());
        return DepartmentMapper.toDto(departmentRepository.save(existing));
    }

    @Override
    public void delete(Long id) {
        if (!departmentRepository.existsById(id)) {
            throw new IllegalArgumentException("Không tìm thấy chuyên khoa");
        }
        departmentRepository.deleteById(id);
    }
}
