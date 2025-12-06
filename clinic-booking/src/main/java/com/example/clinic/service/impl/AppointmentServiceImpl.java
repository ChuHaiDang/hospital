package com.example.clinic.service.impl;

import com.example.clinic.dto.AppointmentDto;
import com.example.clinic.dto.AppointmentRequest;
import com.example.clinic.mapper.AppointmentMapper;
import com.example.clinic.model.Appointment;
import com.example.clinic.model.Doctor;
import com.example.clinic.model.ExamPackage;
import com.example.clinic.model.User;
import com.example.clinic.model.enums.AppointmentStatus;
import com.example.clinic.repository.AppointmentRepository;
import com.example.clinic.repository.DoctorRepository;
import com.example.clinic.repository.ExamPackageRepository;
import com.example.clinic.repository.UserRepository;
import com.example.clinic.service.AppointmentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final UserRepository userRepository;
    private final DoctorRepository doctorRepository;
    private final ExamPackageRepository examPackageRepository;

    public AppointmentServiceImpl(AppointmentRepository appointmentRepository,
                                  UserRepository userRepository,
                                  DoctorRepository doctorRepository,
                                  ExamPackageRepository examPackageRepository) {
        this.appointmentRepository = appointmentRepository;
        this.userRepository = userRepository;
        this.doctorRepository = doctorRepository;
        this.examPackageRepository = examPackageRepository;
    }

    @Override
    public AppointmentDto create(AppointmentRequest request) {
        User patient = userRepository.findById(request.getPatientId())
            .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy bệnh nhân"));
        Doctor doctor = doctorRepository.findById(request.getDoctorId())
            .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy bác sĩ"));
        ExamPackage examPackage = examPackageRepository.findById(request.getExamPackageId())
            .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy gói khám"));

        LocalDate date = LocalDate.parse(request.getAppointmentDate());
        LocalTime time = LocalTime.parse(request.getAppointmentTime());

        long count = appointmentRepository.countByDoctorAndDate(doctor.getId(), date);
        Integer maxPerDay = doctor.getMaxPatientsPerDay() == null ? 0 : doctor.getMaxPatientsPerDay();
        if (maxPerDay > 0 && count >= maxPerDay) {
            throw new IllegalStateException("Bác sĩ đã đủ số lượng bệnh nhân trong ngày");
        }

        Appointment entity = Appointment.builder()
            .appointmentDate(date)
            .appointmentTime(time)
            .paymentMethod(request.getPaymentMethod())
            .note(request.getNote())
            .status(AppointmentStatus.PENDING)
            .createdAt(LocalDateTime.now())
            .patient(patient)
            .doctor(doctor)
            .examPackage(examPackage)
            .build();

        return AppointmentMapper.toDto(appointmentRepository.save(entity));
    }

    @Override
    public List<AppointmentDto> getHistoryByPatient(Long patientId) {
        return appointmentRepository.findHistoryByPatient(patientId).stream()
            .map(AppointmentMapper::toDto)
            .collect(Collectors.toList());
    }

    @Override
    public List<AppointmentDto> getScheduleForDoctorToday(Long doctorId) {
        LocalDate today = LocalDate.now();
        return appointmentRepository.findByDoctorAndDate(doctorId, today).stream()
            .map(AppointmentMapper::toDto)
            .collect(Collectors.toList());
    }

    @Override
    public List<AppointmentDto> getAllScheduleForDoctor(Long doctorId) {
        return appointmentRepository.findAllByDoctorId(doctorId).stream()
                .map(AppointmentMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public AppointmentDto updateStatus(Long appointmentId, AppointmentStatus status) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        appointment.setStatus(status);
        appointmentRepository.save(appointment);

        return AppointmentMapper.toDto(appointment);
    }

}
