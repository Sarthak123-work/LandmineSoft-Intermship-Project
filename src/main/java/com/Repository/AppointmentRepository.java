package com.Repository;

import com.Entity.Appointment;
import com.Entity.Doctor;
import com.Entity.Patient;
import com.Enum.AppointmentStatus;
import org.springframework.stereotype.Repository;



import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    List<Appointment> findByPatient(Patient patient);

    List<Appointment> findByDoctor(Doctor doctor);

    List<Appointment> findByDoctorAndAppointmentDate(Doctor doctor, LocalDate date);

    long countByAppointmentDate(LocalDate date);

    long countByDoctorAndAppointmentDateBetween(
            Doctor doctor,
            LocalDate start,
            LocalDate end
    );

    List<Appointment> findByStatus(AppointmentStatus status);
}
