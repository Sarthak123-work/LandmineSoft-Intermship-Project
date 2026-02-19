package com.DTO;

import jakarta.validation.constraints.NotNull;

public class MedicalRecordRequest {

    @NotNull
    private Long patientId;

    @NotNull
    private Long appointmentId;

    private String diagnosis;
    private String prescription;
    private String dosageInstructions;
    private String notes;

    public MedicalRecordRequest() {}

    public MedicalRecordRequest(Long patientId, Long appointmentId,
                                String diagnosis, String prescription,
                                String dosageInstructions, String notes) {
        this.patientId = patientId;
        this.appointmentId = appointmentId;
        this.diagnosis = diagnosis;
        this.prescription = prescription;
        this.dosageInstructions = dosageInstructions;
        this.notes = notes;
    }

    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }

    public Long getAppointmentId() { return appointmentId; }
    public void setAppointmentId(Long appointmentId) { this.appointmentId = appointmentId; }

    public String getDiagnosis() { return diagnosis; }
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }

    public String getPrescription() { return prescription; }
    public void setPrescription(String prescription) { this.prescription = prescription; }

    public String getDosageInstructions() { return dosageInstructions; }
    public void setDosageInstructions(String dosageInstructions) { this.dosageInstructions = dosageInstructions; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
