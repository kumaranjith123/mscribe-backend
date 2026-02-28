package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.Patients;
import com.example.repository.PatientsRepository;

import java.util.List;

@Service
public class PatientsService
{
     @Autowired
     private PatientsRepository patientsRepository;
     
     public Patients addPatients(Patients patients) {
    	 return patientsRepository.save(patients);
     }

     public List<Patients> getAllPatients() { return patientsRepository.findAll();}

}
