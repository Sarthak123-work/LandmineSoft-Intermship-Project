package com.Controller;

import com.DTO.MedicalRecordRequest;
import com.DTO.MedicalRecordResponse;
import com.Service.MedicalRecordService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class MedicalRecordController {

    @Autowired
    private MedicalRecordService medicalRecordService;


    @PostMapping("/doctors/{doctorId}/records")
    public ResponseEntity<MedicalRecordResponse> addMedicalRecord(
            @PathVariable Long doctorId,
            @Valid @RequestBody MedicalRecordRequest request) {

        return ResponseEntity.ok(
                medicalRecordService.addMedicalRecord(doctorId, request)
        );
    }


    @GetMapping("/patients/{patientId}/records")
    public ResponseEntity<Page<MedicalRecordResponse>> getPatientRecords(
            @PathVariable Long patientId,
            @RequestParam(defaultValue = "0") int page) {

        return ResponseEntity.ok(
                medicalRecordService.getPatientRecords(patientId, page)
        );
    }
}
