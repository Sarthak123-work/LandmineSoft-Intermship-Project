package com.DTO;


import java.time.LocalDate;
import java.time.LocalTime;

public class AppointmentResponse {

    private Long appointmentId;
    private String doctorName;
    private LocalDate date;
    private LocalTime time;
    private String status;

    public AppointmentResponse() {}

    public AppointmentResponse(Long appointmentId, String doctorName,
                               LocalDate date, LocalTime time, String status) {
        this.appointmentId = appointmentId;
        this.doctorName = doctorName;
        this.date = date;
        this.time = time;
        this.status = status;
    }

    public Long getAppointmentId() { return appointmentId; }
    public void setAppointmentId(Long appointmentId) { this.appointmentId = appointmentId; }

    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public LocalTime getTime() { return time; }
    public void setTime(LocalTime time) { this.time = time; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
