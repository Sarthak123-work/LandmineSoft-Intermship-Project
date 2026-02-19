package com.DTO;


import java.time.LocalDateTime;

public class MedicalRecordResponse {

    private String diagnosis;
    private String prescription;
    private String doctorName;
    private LocalDateTime date;

    public MedicalRecordResponse() {}

    public MedicalRecordResponse(String diagnosis, String prescription,
                                 String doctorName, LocalDateTime date) {
        this.diagnosis = diagnosis;
        this.prescription = prescription;
        this.doctorName = doctorName;
        this.date = date;
    }

    public String getDiagnosis() { return diagnosis; }
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }

    public String getPrescription() { return prescription; }
    public void setPrescription(String prescription) { this.prescription = prescription; }

    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }

    public LocalDateTime getDate() { return date; }
    public void setDate(LocalDateTime date) { this.date = date; }
}
