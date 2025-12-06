package com.example.clinic.controller;

import com.example.clinic.dto.ExamPackageDto;
import com.example.clinic.service.ExamPackageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/exam-packages")
public class AdminExamPackageController {

    private final ExamPackageService examPackageService;

    public AdminExamPackageController(ExamPackageService examPackageService) {
        this.examPackageService = examPackageService;
    }

    @GetMapping
    public ResponseEntity<List<ExamPackageDto>> getAll() {
        return ResponseEntity.ok(examPackageService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExamPackageDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(examPackageService.getById(id));
    }

    @GetMapping("/department/{departmentId}")
    public ResponseEntity<List<ExamPackageDto>> getByDepartment(@PathVariable Long departmentId) {
        return ResponseEntity.ok(examPackageService.getByDepartment(departmentId));
    }

    @PostMapping
    public ResponseEntity<ExamPackageDto> create(@RequestBody ExamPackageDto dto) {
        return ResponseEntity.ok(examPackageService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExamPackageDto> update(@PathVariable Long id, @RequestBody ExamPackageDto dto) {
        return ResponseEntity.ok(examPackageService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        examPackageService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
