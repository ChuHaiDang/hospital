package com.example.clinic.repository;

import com.example.clinic.model.ExamPackage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExamPackageRepository extends JpaRepository<ExamPackage, Long> {
    List<ExamPackage> findByDepartment_Id(Long departmentId);
}
