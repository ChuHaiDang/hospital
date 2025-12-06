package com.example.clinic.controller;

import com.example.clinic.dto.DashboardSummaryDTO;
import com.example.clinic.dto.RevenueChartDTO;
import com.example.clinic.service.impl.DashboardService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/admin/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/summary")
    public DashboardSummaryDTO getSummary() {
        return dashboardService.getSummary();
    }

    // Mặc định: 30 ngày gần nhất
    @GetMapping("/revenue-chart")
    public List<RevenueChartDTO> getRevenueChart(
            @RequestParam int month,
            @RequestParam int year) {
        return dashboardService.getRevenueByMonth(month, year);
    }

    // Cho phép truyền khoảng thời gian custom: /revenue-chart?start=2025-01-01&end=2025-01-31
    @GetMapping("/revenue-chart/custom")
    public List<RevenueChartDTO> getRevenueChartCustom(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end
    ) {
        return dashboardService.getRevenueChart(start, end);
    }
}

