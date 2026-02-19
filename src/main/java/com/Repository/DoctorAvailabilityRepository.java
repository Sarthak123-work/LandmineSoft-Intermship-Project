package com.Repository;

import com.Entity.Doctor;
import com.Entity.DoctorAvailability;


import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;
import java.util.List;

public interface DoctorAvailabilityRepository
        extends JpaRepository<DoctorAvailability, Long> {

    Optional<DoctorAvailability>
    findByDoctorAndAvailableDateAndTimeSlotAndBookedFalse(
            Doctor doctor,
            LocalDate availableDate,
            LocalTime timeSlot
    );

    List<DoctorAvailability>
    findByDoctorAndAvailableDate(
            Doctor doctor,
            LocalDate availableDate
    );
}
