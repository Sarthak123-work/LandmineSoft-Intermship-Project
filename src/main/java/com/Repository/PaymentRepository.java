package com.Repository;


import com.Entity.Doctor;
import com.Entity.Payment;
import com.Enum.PaymentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;
import java.math.BigDecimal;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    List<Payment> findByDoctorAndPaymentStatus(
            Doctor doctor,
            PaymentStatus status
    );

    @Query("""
        SELECT COALESCE(SUM(p.amount), 0)
        FROM Payment p
        WHERE p.doctor = :doctor
        AND p.paymentStatus = 'PAID'
        AND p.paidAt BETWEEN :start AND :end
    """)
    BigDecimal calculateDoctorRevenue(
            Doctor doctor,
            LocalDateTime start,
            LocalDateTime end
    );

    long countByPaymentStatus(PaymentStatus status);
}
