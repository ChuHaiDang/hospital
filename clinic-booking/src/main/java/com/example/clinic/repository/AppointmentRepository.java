package com.example.clinic.repository;

import com.example.clinic.dto.RevenueChartDTO;
import com.example.clinic.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    @Query("select a from Appointment a where a.patient.id = :patientId order by a.appointmentDate desc, a.appointmentTime desc")
    List<Appointment> findHistoryByPatient(@Param("patientId") Long patientId);

    @Query("select a from Appointment a where a.doctor.id = :doctorId and a.appointmentDate = :date order by a.appointmentTime asc")
    List<Appointment> findByDoctorAndDate(@Param("doctorId") Long doctorId, @Param("date") LocalDate date);

    @Query("select a from Appointment a where a.doctor.userId = :doctorId")
    List<Appointment> findAllByDoctorId(@Param("doctorId") Long doctorId);

    @Query("select count(a) from Appointment a where a.doctor.id = :doctorId and a.appointmentDate = :date")
    long countByDoctorAndDate(@Param("doctorId") Long doctorId, @Param("date") LocalDate date);

    @Query("SELECT COALESCE(SUM(a.examPackage.price), 0) " +
            "FROM Appointment a " +
            "WHERE a.status = com.example.clinic.model.enums.AppointmentStatus.CONFIRMED")
    BigDecimal getTotalRevenue();

    // Tổng số lịch khám (mọi trạng thái)
    @Query("SELECT COUNT(a) FROM Appointment a")
    Long getTotalAppointments();

    // Số lịch bị huỷ
    @Query("SELECT COUNT(a) " +
            "FROM Appointment a " +
            "WHERE a.status = com.example.clinic.model.enums.AppointmentStatus.CANCELLED")
    Long getCanceledAppointments();

    // Doanh thu theo ngày trong khoảng [start, end]
    @Query("SELECT new com.example.clinic.dto.RevenueChartDTO(" +
            "       a.appointmentDate, " +
            "       SUM(a.examPackage.price) " +
            ") " +
            "FROM Appointment a " +
            "WHERE a.status = com.example.clinic.model.enums.AppointmentStatus.CONFIRMED " +
            "  AND a.appointmentDate BETWEEN :start AND :end " +
            "GROUP BY a.appointmentDate " +
            "ORDER BY a.appointmentDate")
    List<RevenueChartDTO> getRevenueByDate(@Param("start") LocalDate start,
                                           @Param("end") LocalDate end);

    @Query("""
    SELECT new com.example.clinic.dto.RevenueChartDTO(
        a.appointmentDate,
        SUM(a.examPackage.price)
    )
    FROM Appointment a
    WHERE a.status = com.example.clinic.model.enums.AppointmentStatus.CONFIRMED
      AND MONTH(a.appointmentDate) = :month
      AND YEAR(a.appointmentDate) = :year
    GROUP BY a.appointmentDate
    ORDER BY a.appointmentDate
""")
    List<RevenueChartDTO> getRevenueByMonth(
            @Param("month") int month,
            @Param("year") int year
    );

}
