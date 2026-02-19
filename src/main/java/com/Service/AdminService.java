package com.Service;

import com.DTO.DashboardStatsResponse;
import com.DTO.RevenueResponse;
import com.Entity.Doctor;
import com.Enum.PaymentStatus;
import com.Exception.ResourceNotFoundException;
import com.Repository.AppointmentRepository;
import com.Repository.DoctorRepository;
import com.Repository.PatientRepository;
import com.Repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Service
public class AdminService {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private PatientRepository patientRepository;

    public RevenueResponse getRevenue(Long doctorId, LocalDate from, LocalDate to) {

        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow(
                ()-> new ResourceNotFoundException("Doctor Not Found!")
        );

        BigDecimal total= paymentRepository.calculateDoctorRevenue(
                doctor,
                from.atStartOfDay(),
                to.atTime(LocalTime.MAX)
        );

        long appointments=appointmentRepository.countByDoctorAndAppointmentDateBetween(
                doctor,from,to
        );

        return new RevenueResponse(total,appointments);
    }


    public DashboardStatsResponse getStats() {

        long totalPatients = patientRepository.count();
        long totalDoctors = doctorRepository.count();

        long todayAppointments =
                appointmentRepository.countByAppointmentDate(LocalDate.now());

        long monthlyRevenue =
                paymentRepository
                        .countByPaymentStatus(PaymentStatus.PAID);

        return new DashboardStatsResponse(
                totalPatients,
                totalDoctors,
                todayAppointments,
                monthlyRevenue
        );
    }
}
