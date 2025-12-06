package com.example.clinic.repository;

import com.example.clinic.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    List<Doctor> findByDepartment_Id(Long departmentId);
    Boolean deleteByUserId(Long userid);
}
