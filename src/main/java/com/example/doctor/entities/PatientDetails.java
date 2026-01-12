package com.example.doctor.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class PatientDetails {

    @Id
            @GeneratedValue(strategy = GenerationType.IDENTITY)
    String PatientId;
    String PatientName;
    int PatientAge;
    String PatientGender;
    String PatientAddress;
    String PatientPhone;
    String PatientEmail;
    String PatientMedicalHistory;

    public PatientDetails(String patientId, String patientName, int patientAge, String patientGender, String patientAddress, String patientPhone, String patientEmail, String patientMedicalHistory) {
        PatientId = patientId;
        PatientName = patientName;
        PatientAge = patientAge;
        PatientGender = patientGender;
        PatientAddress = patientAddress;
        PatientPhone = patientPhone;
        PatientEmail = patientEmail;
        PatientMedicalHistory = patientMedicalHistory;
    }

    public PatientDetails() {
    }

    public String getPatientId() {
        return PatientId;
    }

    public void setPatientId(String patientId) {
        PatientId = patientId;
    }

    public String getPatientName() {
        return PatientName;
    }

    public void setPatientName(String patientName) {
        PatientName = patientName;
    }

    public int getPatientAge() {
        return PatientAge;
    }

    public void setPatientAge(int patientAge) {
        PatientAge = patientAge;
    }

    public String getPatientGender() {
        return PatientGender;
    }

    public void setPatientGender(String patientGender) {
        PatientGender = patientGender;
    }

    public String getPatientAddress() {
        return PatientAddress;
    }

    public void setPatientAddress(String patientAddress) {
        PatientAddress = patientAddress;
    }

    public String getPatientPhone() {
        return PatientPhone;
    }

    public void setPatientPhone(String patientPhone) {
        PatientPhone = patientPhone;
    }

    public String getPatientEmail() {
        return PatientEmail;
    }

    public void setPatientEmail(String patientEmail) {
        PatientEmail = patientEmail;
    }

    public String getPatientMedicalHistory() {
        return PatientMedicalHistory;
    }

    public void setPatientMedicalHistory(String patientMedicalHistory) {
        PatientMedicalHistory = patientMedicalHistory;
    }
}
