package com.example.clinic.service.impl;


import com.example.clinic.dto.DashboardSummaryDTO;
import com.example.clinic.dto.RevenueChartDTO;
import com.example.clinic.repository.AppointmentRepository;
import com.example.clinic.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class DashboardService {

    private final AppointmentRepository appointmentRepository;
    private final UserRepository userRepository;

    public DashboardService(AppointmentRepository appointmentRepository,
                            UserRepository userRepository) {
        this.appointmentRepository = appointmentRepository;
        this.userRepository = userRepository;
    }

    public DashboardSummaryDTO getSummary() {
        BigDecimal totalRevenue = appointmentRepository.getTotalRevenue();
        Long totalAppointments = appointmentRepository.getTotalAppointments();
        Long totalUsers = userRepository.getTotalUsers();
        Long canceledAppointments = appointmentRepository.getCanceledAppointments();

        double cancelRate = (totalAppointments == 0)
                ? 0
                : (canceledAppointments * 100.0 / totalAppointments);

        return new DashboardSummaryDTO(
                totalRevenue,
                totalAppointments,
                totalUsers,
                canceledAppointments,
                cancelRate
        );
    }

    public List<RevenueChartDTO> getRevenueChartLast30Days() {
        LocalDate end = LocalDate.now();
        LocalDate start = end.minusDays(30);
        return appointmentRepository.getRevenueByDate(start, end);
    }

    public List<RevenueChartDTO> getRevenueChart(LocalDate start, LocalDate end) {
        return appointmentRepository.getRevenueByDate(start, end);
    }

    public List<RevenueChartDTO> getRevenueByMonth(int month, int year) {
        return appointmentRepository.getRevenueByMonth(month, year);
    }
}

