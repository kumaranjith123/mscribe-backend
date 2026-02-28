package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.Patients;

public interface PatientsRepository extends JpaRepository<Patients, Long>{

}
