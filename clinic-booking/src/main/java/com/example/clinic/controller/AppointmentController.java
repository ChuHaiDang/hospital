package com.example.clinic.controller;

import com.example.clinic.dto.AppointmentDto;
import com.example.clinic.dto.AppointmentRequest;
import com.example.clinic.model.enums.AppointmentStatus;
import com.example.clinic.service.AppointmentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping
    public ResponseEntity<AppointmentDto> create(@Valid @RequestBody AppointmentRequest request) {
        return ResponseEntity.ok(appointmentService.create(request));
    }

    @GetMapping("/history/{patientId}")
    public ResponseEntity<List<AppointmentDto>> getHistory(@PathVariable Long patientId) {
        return ResponseEntity.ok(appointmentService.getHistoryByPatient(patientId));
    }

    @GetMapping("/schedule/doctor/{doctorId}")
    public ResponseEntity<List<AppointmentDto>> getDoctorScheduleToday(@PathVariable Long doctorId) {
        return ResponseEntity.ok(appointmentService.getAllScheduleForDoctor(doctorId));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<AppointmentDto> updateStatus(
            @PathVariable Long id,
            @RequestParam AppointmentStatus status) {
        return ResponseEntity.ok(appointmentService.updateStatus(id, status));
    }
}
