package com.Service;

import com.DTO.PaymentRequest;
import com.DTO.PaymentResponse;
import com.Entity.Appointment;
import com.Entity.Payment;
import com.Enum.PaymentStatus;
import com.Exception.ResourceNotFoundException;
import com.Repository.AppointmentRepository;
import com.Repository.PaymentRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Transactional
    public PaymentResponse createPayment(Long appointmentId, @Valid PaymentRequest paymentRequest) {

        Appointment appointment=appointmentRepository.findById(appointmentId).orElseThrow(
                ()-> new ResourceNotFoundException("Appointment Not Found!")
        );

        Payment payment=new Payment();
        payment.setAppointment(appointment);
        payment.setPatient(appointment.getPatient());
        payment.setDoctor(appointment.getDoctor());
        payment.setAmount(paymentRequest.getAmount());
        payment.setPaymentMethod(paymentRequest.getPaymentMethod());
        payment.setPaymentStatus(PaymentStatus.PENDING);

        paymentRepository.save(payment);

        return new PaymentResponse(
                payment.getId(),
                payment.getAmount(),
                payment.getPaymentMethod(),
                payment.getPaymentStatus(),
                null,null
        );

    }

    @Transactional
    public PaymentResponse updateStatus(Long paymentId, PaymentStatus status) {

        Payment payment=paymentRepository.findById(paymentId).orElseThrow(
                ()-> new ResourceNotFoundException("Payment not found!")
        );

        payment.setPaymentStatus(status);

        if(status==PaymentStatus.PAID){
            payment.setTransactionId(UUID.randomUUID().toString());
            payment.setPaidAt(LocalDateTime.now());
        }

        return new PaymentResponse(
                payment.getId(),
                payment.getAmount(),
                payment.getPaymentMethod(),
                payment.getPaymentStatus(),
                payment.getTransactionId(),
                payment.getTransactionId()
        );
    }
}
