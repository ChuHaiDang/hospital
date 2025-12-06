package com.example.clinic.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RevenueChartDTO {

    private LocalDate date;        // ngày
    private BigDecimal revenue;    // doanh thu trong ngày

}
