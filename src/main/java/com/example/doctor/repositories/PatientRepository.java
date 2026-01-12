package com.example.doctor.repositories;

import com.example.doctor.entities.PatientDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<PatientDetails , String> {

}
