package com.example.clinic.controller;

import com.example.clinic.dto.DepartmentDto;
import com.example.clinic.dto.DoctorDto;
import com.example.clinic.dto.ExamPackageDto;
import com.example.clinic.service.DepartmentService;
import com.example.clinic.service.DoctorService;
import com.example.clinic.service.ExamPackageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/public/departments")
public class DepartmentPublicController {

    private final DepartmentService departmentService;
    private final DoctorService doctorService;
    private final ExamPackageService examPackageService;

    public DepartmentPublicController(DepartmentService departmentService,
                                      DoctorService doctorService,
                                      ExamPackageService examPackageService) {
        this.departmentService = departmentService;
        this.doctorService = doctorService;
        this.examPackageService = examPackageService;
    }

    @GetMapping
    public ResponseEntity<List<DepartmentDto>> getDepartments() {
        return ResponseEntity.ok(departmentService.getAll());
    }

    @GetMapping("/{departmentId}/doctors")
    public ResponseEntity<List<DoctorDto>> getDoctorsByDepartment(@PathVariable Long departmentId) {
        return ResponseEntity.ok(doctorService.getByDepartment(departmentId));
    }

    @GetMapping("/{departmentId}/exam-packages")
    public ResponseEntity<List<ExamPackageDto>> getExamPackagesByDepartment(@PathVariable Long departmentId) {
        return ResponseEntity.ok(examPackageService.getByDepartment(departmentId));
    }
}
