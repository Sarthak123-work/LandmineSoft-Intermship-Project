package com.Entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "doctor_availability",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"doctor_id", "available_date", "time_slot"})
        })
public class DoctorAvailability {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;

    @Column(name = "available_date", nullable = false)
    private LocalDate availableDate;

    @Column(name = "time_slot", nullable = false)
    private LocalTime timeSlot;

    @Column(nullable = false)
    private Boolean booked = false;

    public DoctorAvailability() {}

    public DoctorAvailability(Doctor doctor, LocalDate availableDate, LocalTime timeSlot, Boolean booked) {
        this.doctor = doctor;
        this.availableDate = availableDate;
        this.timeSlot = timeSlot;
        this.booked = booked;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public Doctor getDoctor() { return doctor; }
    public void setDoctor(Doctor doctor) { this.doctor = doctor; }
    public LocalDate getAvailableDate() { return availableDate; }
    public void setAvailableDate(LocalDate availableDate) { this.availableDate = availableDate; }
    public LocalTime getTimeSlot() { return timeSlot; }
    public void setTimeSlot(LocalTime timeSlot) { this.timeSlot = timeSlot; }
    public Boolean getBooked() { return booked; }
    public void setBooked(Boolean booked) { this.booked = booked; }
}
