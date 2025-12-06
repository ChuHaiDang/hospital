package com.example.clinic.service.impl;

import com.example.clinic.dto.DoctorDto;
import com.example.clinic.mapper.DoctorMapper;
import com.example.clinic.model.Department;
import com.example.clinic.model.Doctor;
import com.example.clinic.repository.DepartmentRepository;
import com.example.clinic.repository.DoctorRepository;
import com.example.clinic.service.DoctorService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;
    private final DepartmentRepository departmentRepository;

    public DoctorServiceImpl(DoctorRepository doctorRepository,
                             DepartmentRepository departmentRepository) {
        this.doctorRepository = doctorRepository;
        this.departmentRepository = departmentRepository;
    }

    @Override
    public List<DoctorDto> getAll() {
        return doctorRepository.findAll().stream()
            .map(DoctorMapper::toDto)
            .collect(Collectors.toList());
    }

    @Override
    public DoctorDto getById(Long id) {
        Doctor doctor = doctorRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy bác sĩ"));
        return DoctorMapper.toDto(doctor);
    }

    @Override
    public DoctorDto create(DoctorDto dto) {
        Department dept = null;
        if (dto.getDepartmentId() != null) {
            dept = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy chuyên khoa"));
        }
        Doctor entity = DoctorMapper.toEntity(dto, dept);
        entity.setId(null);
        return DoctorMapper.toDto(doctorRepository.save(entity));
    }

    @Override
    public DoctorDto update(Long id, DoctorDto dto) {
        Doctor existing = doctorRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy bác sĩ"));
        Department dept = null;
        if (dto.getDepartmentId() != null) {
            dept = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy chuyên khoa"));
        }
        existing.setFullName(dto.getFullName());
        existing.setPhone(dto.getPhone());
        existing.setEmail(dto.getEmail());
        existing.setMaxPatientsPerDay(dto.getMaxPatientsPerDay());
        existing.setTrainingProcess(dto.getTrainingProcess());
        existing.setDescription(dto.getDescription());
        existing.setBasePrice(dto.getBasePrice());
        existing.setDepartment(dept);
        return DoctorMapper.toDto(doctorRepository.save(existing));
    }

    @Override
    public void delete(Long id) {
        if (!doctorRepository.existsById(id)) {
            throw new IllegalArgumentException("Không tìm thấy bác sĩ");
        }
        doctorRepository.deleteById(id);
    }


    @Override
    public List<DoctorDto> getByDepartment(Long departmentId) {
        return doctorRepository.findByDepartment_Id(departmentId).stream()
            .map(DoctorMapper::toDto)
            .collect(Collectors.toList());
    }

    @Override
    public void deleteByUserId(Long id) {
        doctorRepository.deleteByUserId(id);
    }
}
