package com.example.clinic.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DashboardSummaryDTO {
    private BigDecimal totalRevenue;      // tổng doanh thu
    private Long totalAppointments;       // tổng số lịch khám
    private Long totalUsers;              // tổng số user (hoặc bệnh nhân)
    private Long canceledAppointments;    // số lịch bị huỷ
    private Double cancelRate;
}
