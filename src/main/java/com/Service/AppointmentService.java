package com.Service;

import com.DTO.AppointmentRequest;
import com.DTO.AppointmentResponse;
import com.Entity.Appointment;
import com.Entity.Doctor;
import com.Entity.DoctorAvailability;
import com.Entity.Patient;
import com.Enum.AppointmentStatus;
import com.Exception.CancellationNotAllowedException;
import com.Exception.ResourceNotFoundException;
import com.Repository.AppointmentRepository;
import com.Repository.DoctorAvailabilityRepository;
import com.Repository.DoctorRepository;
import com.Repository.PatientRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;

public class AppointmentService {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private DoctorAvailabilityRepository availabilityRepository;


    public AppointmentResponse bookAppointment(Long patientId,
                                               @Valid AppointmentRequest appointmentRequest) {

        Patient patient=patientRepository.findById(patientId).orElseThrow(
                ()-> new ResourceNotFoundException("Patient Not Found")
        );

        Doctor doctor = doctorRepository.findById(appointmentRequest.getDoctorId()).orElseThrow(
                ()-> new ResourceNotFoundException("Doctor Not Found")
        );

        DoctorAvailability doctorAvailability= availabilityRepository.findByDoctorAndAvailableDateAndTimeSlotAndBookedFalse(
                doctor,
                appointmentRequest.getDate(),
                appointmentRequest.getPreferredTime()
        ).orElseThrow(()-> new ResourceNotFoundException("Slot not Available"));

        doctorAvailability.setBooked(true);
        availabilityRepository.save(doctorAvailability);

        Appointment appointment = new Appointment();
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setAppointmentDate(appointmentRequest.getDate());
        appointment.setTimeSlot(appointmentRequest.getPreferredTime());
        appointment.setStatus(AppointmentStatus.PENDING);

        appointmentRepository.save(appointment);

        return new AppointmentResponse(
                appointment.getId(),
                doctor.getName(),
                appointment.getAppointmentDate(),
                appointment.getTimeSlot(),
                appointment.getStatus().name()
        );

    }

    @Transactional
    public void cancelAppointment(Long appointmentId) {

        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Appointment not found"));

        LocalDateTime appointmentDateTime =
                LocalDateTime.of(
                        appointment.getAppointmentDate(),
                        appointment.getTimeSlot()
                );

        // 24-hour rule check
        if (appointmentDateTime.minusHours(24)
                .isBefore(LocalDateTime.now())) {
            throw new CancellationNotAllowedException(
                    "Cannot cancel within 24 hours of appointment");
        }

        // Update status
        appointment.setStatus(AppointmentStatus.CANCELLED);
        appointmentRepository.save(appointment);

        // Free slot
        DoctorAvailability availability =
                availabilityRepository
                        .findByDoctorAndAvailableDateAndTimeSlotAndBookedFalse(
                                appointment.getDoctor(),
                                appointment.getAppointmentDate(),
                                appointment.getTimeSlot()
                        )
                        .orElse(null);

        if (availability != null) {
            availability.setBooked(false);
            availabilityRepository.save(availability);
        }
    }

    public AppointmentResponse getAppointmentById(Long appointmentId) {
        Appointment appointment=appointmentRepository.findById(appointmentId).orElseThrow(
                ()-> new ResourceNotFoundException("Appointment Not Found")
        );

        return new AppointmentResponse(
                appointment.getId(),
                appointment.getDoctor().getName(),
                appointment.getAppointmentDate(),
                appointment.getTimeSlot(),
                appointment.getStatus().name()
        );
    }
}
