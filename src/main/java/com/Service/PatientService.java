package com.Service;

import com.DTO.AppointmentResponse;
import com.DTO.MedicalRecordResponse;
import com.Entity.Appointment;
import com.Entity.MedicalRecord;
import com.Entity.Patient;
import com.Exception.ResourceNotFoundException;
import com.Repository.AppointmentRepository;
import com.Repository.MedicalRecordRepository;
import com.Repository.PatientRepository;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private MedicalRecordRepository medicalRecordRepository;

    public Object createPatient(@Valid Patient patient) {

        if(patientRepository.existsByEmail(patient.getEmail())){
            throw new IllegalArgumentException("Email already exists");
        }

        return patientRepository.save(patient);
    }

    public Patient getPatient(@Valid Long id) {
        return patientRepository.findById(id).orElseThrow(
                ()-> new ResourceNotFoundException("Patient not found with id: " + id));
    }


    public List<AppointmentResponse> getPatientAppointments(Long patientId) {

        Patient patient = getPatient(patientId);

        List<Appointment> appointments =
                appointmentRepository.findByPatient(patient);

        return appointments.stream()
                .map(appointment -> new AppointmentResponse(
                        appointment.getId(),
                        appointment.getDoctor().getName(),
                        appointment.getAppointmentDate(),
                        appointment.getTimeSlot(),
                        appointment.getStatus().name()
                ))
                .collect(Collectors.toList());
    }


    public Page<MedicalRecordResponse> getPatientRecords(Long patientId, int page) {

        Patient patient = getPatient(patientId);

        Pageable pageable = PageRequest.of(page, 5, Sort.by("recordDate").descending());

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
