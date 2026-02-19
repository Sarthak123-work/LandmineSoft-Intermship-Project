package com.Controller;

import com.DTO.AppointmentResponse;
import com.DTO.MedicalRecordResponse;
import com.Entity.Patient;
import com.Service.MainService;
import com.Service.PatientService;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    @Autowired
    private PatientService patientservice;

    @PostMapping
    public ResponseEntity<?> createPatient(@Valid @RequestBody Patient patient){
        return ResponseEntity.ok(patientservice.createPatient(patient));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Patient> getPatient(@Valid @PathVariable Long id){
        return ResponseEntity.ok(patientservice.getPatient(id));
    }

    @GetMapping("/{id}/appointments")
    public ResponseEntity<List<AppointmentResponse>> getPatientResponse(@PathVariable Long id){
        return ResponseEntity.ok(patientservice.getPatientAppointments(id));
    }

    @GetMapping("/{id}/records")
    public ResponseEntity<Page<MedicalRecordResponse>>
    getPatientRecords(@PathVariable Long id,
                      @RequestParam(defaultValue = "0") int page) {
        return ResponseEntity.ok(
                (Page<MedicalRecordResponse>) patientservice.getPatientRecords(id, page)
        );}



}
