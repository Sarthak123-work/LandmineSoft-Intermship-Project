package com.Service;

import com.Entity.Doctor;
import com.Entity.DoctorAvailability;
import com.Exception.ResourceNotFoundException;
import com.Repository.DoctorAvailabilityRepository;
import com.Repository.DoctorRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private DoctorAvailabilityRepository doctorAvailabilityRepository;



    public Doctor createDoctor(@Valid Doctor doctor) {
        if(doctorRepository.existsByEmail(doctor.getEmail())){
            throw new IllegalArgumentException("Doctor Already exists with given Email");
        }
        return doctorRepository.save(doctor);
    }

    public Doctor getDoctorById(Long id) {
        return doctorRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Doctor Not found using id:"+id));
    }
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }


    public DoctorAvailability addAvailability(Long doctorId, LocalDate date, LocalTime time) {
        Doctor doctor=getDoctorById(doctorId);

        DoctorAvailability doctorAvailability=new DoctorAvailability(doctor,date,time,false);

        return doctorAvailabilityRepository.save(doctorAvailability);

    }

    public List<DoctorAvailability> getAvailabilityByDate(Long doctorId, LocalDate date) {
        Doctor doctor=getDoctorById(doctorId);

        return doctorAvailabilityRepository.findByDoctorAndAvailableDate(doctor,date);
    }
}
