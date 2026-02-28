package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.Doctors;
import com.example.repository.DoctorsRepository;


@Service
public class DoctorsService 
{
	@Autowired
    private DoctorsRepository doctorsRepository;

    public Doctors createPatient(Doctors patient) {
        return doctorsRepository.save(patient);
    }

    public Doctors getByDoctorIdAndPassword(String doctorId, String password) {
        return doctorsRepository
                .findByDoctorIdAndPassword(doctorId, password)
                .orElseThrow(() -> new RuntimeException("Invalid doctorId or password"));
    }
}
