package com.Repository;


import com.Entity.MedicalRecord;
import com.Entity.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicalRecordRepository
        extends JpaRepository<MedicalRecord, Long> {

    Page<MedicalRecord> findByPatient(Patient patient, Pageable pageable);
}
