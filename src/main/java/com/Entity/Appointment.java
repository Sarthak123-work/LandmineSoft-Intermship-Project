package com.Entity;
import com.Enum.AppointmentStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "Appointment")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;


    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;

    @NotNull(message = "Appointment date is required")
    @Column(nullable = false)
    private LocalDate appointmentDate;

    @NotNull(message = "Time slot is required")
    @Column(nullable = false)
    private LocalTime timeSlot;

    public Appointment() {

    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    @NotNull(message = "Appointment status is required")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 15)
    private AppointmentStatus status;

    @Size(max = 1000, message = "Symptoms too long")
    @Column(columnDefinition = "TEXT")
    private String symptoms;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // Auto-set createdAt
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    public LocalTime getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(LocalTime timeSlot) {
        this.timeSlot = timeSlot;
    }

    public String getSymptoms() {
        return symptoms;
    }

    public void setSymptoms(String symptoms) {
        this.symptoms = symptoms;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public Appointment(LocalDate appointmentDate, LocalDateTime createdAt, Long id, Patient patient, AppointmentStatus status, String symptoms, LocalTime timeSlot) {
        this.appointmentDate = appointmentDate;
        this.createdAt = createdAt;
        this.id = id;
        this.patient = patient;
        this.status = status;
        this.symptoms = symptoms;
        this.timeSlot = timeSlot;
    }

    public Appointment(LocalTime timeSlot, String symptoms, AppointmentStatus status, Patient patient, Long id, Doctor doctor, LocalDateTime createdAt, LocalDate appointmentDate) {
        this.timeSlot = timeSlot;
        this.symptoms = symptoms;
        this.status = status;
        this.patient = patient;
        this.id = id;
        this.doctor = doctor;
        this.createdAt = createdAt;
        this.appointmentDate = appointmentDate;
    }

    @Override
    public String toString() {
        return "Appointment{" +
                "appointmentDate=" + appointmentDate +
                ", id=" + id +
                ", patient=" + patient +
                ", timeSlot=" + timeSlot +
                ", status=" + status +
                ", symptoms='" + symptoms + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}
