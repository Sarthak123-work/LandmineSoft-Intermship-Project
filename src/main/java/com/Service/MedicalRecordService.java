package com.Service;

import com.DTO.MedicalRecordRequest;
import com.DTO.MedicalRecordResponse;
import com.Entity.Appointment;
import com.Entity.Doctor;
import com.Entity.MedicalRecord;
import com.Entity.Patient;
import com.Enum.AppointmentStatus;
import com.Exception.ResourceNotFoundException;
import com.Repository.AppointmentRepository;
import com.Repository.DoctorRepository;
import com.Repository.MedicalRecordRepository;
import com.Repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class MedicalRecordService {

    @Autowired
    private MedicalRecordRepository medicalRecordRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;


    @Transactional
    public MedicalRecordResponse addMedicalRecord(
            Long doctorId,
            MedicalRecordRequest request) {


        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Doctor not found"));


        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Patient not found"));


        Appointment appointment =
                appointmentRepository.findById(request.getAppointmentId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Appointment not found"));


        MedicalRecord record = new MedicalRecord();
        record.setDoctor(doctor);
        record.setPatient(patient);
        record.setAppointment(appointment);
        record.setDiagnosis(request.getDiagnosis());
        record.setPrescription(request.getPrescription());
        record.setDosageInstructions(request.getDosageInstructions());
        record.setNotes(request.getNotes());
        record.setRecordDate(LocalDateTime.now());

        medicalRecordRepository.save(record);


        appointment.setStatus(AppointmentStatus.COMPLETED);
        appointmentRepository.save(appointment);


        return new MedicalRecordResponse(
                record.getDiagnosis(),
                record.getPrescription(),
                doctor.getName(),
                record.getRecordDate()
        );
    }

    
    public Page<MedicalRecordResponse> getPatientRecords(
            Long patientId,
            int page) {

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Patient not found"));

        Pageable pageable = PageRequest.of(
                page,
                5,
                Sort.by("recordDate").descending()
        );

        Page<MedicalRecord> records =
                medicalRecordRepository.findByPatient(patient, pageable);

        return records.map(record ->
                new MedicalRecordResponse(
                        record.getDiagnosis(),
                        record.getPrescription(),
                        record.getDoctor().getName(),
                        record.getRecordDate()
                )
        );
    }
}
