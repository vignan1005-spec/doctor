package com.example.doctor.controllers;

import com.example.doctor.dtos.UserSummaryDTO;
import com.example.doctor.dtos.PatientProfileDTO;
import com.example.doctor.entities.PatientDetails;
import com.example.doctor.entities.PatientProfile;
import com.example.doctor.entities.User;
import com.example.doctor.repositories.PatientRepository;
import com.example.doctor.services.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/patients")
public class PatientController {

    private final UserService userService;
    private final PatientRepository patientRepository;

    public PatientController(UserService userService, PatientRepository patientRepository) {
        this.userService = userService;
        this.patientRepository = patientRepository;
    }

    @GetMapping("/me")
    public ResponseEntity<UserSummaryDTO> me() {
        User user = userService.getCurrentUser();
        UserSummaryDTO dto = new UserSummaryDTO();
        dto.setId(user.getId());
        dto.setEmail(user.getEmail());
        dto.setFirstName(user.getFirstName());
        dto.setLastName(user.getLastName());
        dto.setPhone(user.getPhone());
        dto.setRole(user.getRole().name());
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/me/profile")
    public ResponseEntity<PatientProfileDTO> getProfile() {
        User user = userService.getCurrentUser();
        PatientProfile profile = userService.getOrCreatePatientProfile(user);
        PatientProfileDTO dto = userService.toDto(profile);
        return ResponseEntity.ok(dto);
    }

    @PutMapping("/me/profile")
    public ResponseEntity<PatientProfileDTO> updateProfile(@Valid @RequestBody PatientProfileDTO updated) {
        User user = userService.getCurrentUser();
        PatientProfile saved = userService.updatePatientProfile(user, updated);
        PatientProfileDTO dto = userService.toDto(saved);
        return ResponseEntity.ok(dto);
    }

    @PostMapping("/adduser")
    public ResponseEntity<String> adduser(){
        PatientDetails patients = new PatientDetails();
        patients.setPatientAge(18);
        patients.setPatientEmail("patient123@gmail.com");
        patients.setPatientGender("Male");
        patients.setPatientName("XYZ");
        patients.setPatientPhone("9876543210");
        patients.setPatientAddress("123, Main Street, City");
        patients.setPatientId("12345");
        patients.setPatientMedicalHistory("No known allergies. Previous surgery in 2020.");

        patientRepository.save(patients);

        return ResponseEntity.ok("User Added Successfully");
    }

    @GetMapping("/getallPatients")
    public ResponseEntity<List<PatientDetails>> getAllPatients() {
        List<PatientDetails> patients = patientRepository.findAll();
        return ResponseEntity.ok(patients);
    }
    @GetMapping("/test")
    public ResponseEntity<String> test(){
        return ResponseEntity.ok("Test Successful");
    }
}
