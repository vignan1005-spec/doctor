package com.example.doctor.services;

import com.example.doctor.dtos.PatientProfileDTO;
import com.example.doctor.entities.PatientProfile;
import com.example.doctor.entities.User;
import com.example.doctor.repositories.PatientProfileRepository;
import com.example.doctor.repositories.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PatientProfileRepository patientProfileRepository;

    public UserService(UserRepository userRepository, PatientProfileRepository patientProfileRepository) {
        this.userRepository = userRepository;
        this.patientProfileRepository = patientProfileRepository;
    }

    public Optional<User> findById(UUID id) {
        return userRepository.findById(id);
    }

    public User getCurrentUser() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof User) {
            return (User) principal;
        }
        throw new IllegalStateException("No authenticated user");
    }

    @Transactional
    public PatientProfile getOrCreatePatientProfile(User user) {
        return patientProfileRepository.findByUser(user).orElseGet(() -> {
            PatientProfile p = new PatientProfile();
            p.setUser(user);
            return patientProfileRepository.save(p);
        });
    }

    @Transactional
    public PatientProfile updatePatientProfile(User user, PatientProfile updated) {
        PatientProfile profile = patientProfileRepository.findByUser(user).orElseGet(() -> {
            PatientProfile p = new PatientProfile();
            p.setUser(user);
            return p;
        });

        profile.setGender(updated.getGender());
        profile.setAddress(updated.getAddress());
        profile.setMedicalHistory(updated.getMedicalHistory());

        return patientProfileRepository.save(profile);
    }

    // DTO mapping helpers
    public PatientProfileDTO toDto(PatientProfile profile) {
        PatientProfileDTO dto = new PatientProfileDTO();
        dto.setAddress(profile.getAddress());
        dto.setGender(profile.getGender());
        dto.setMedicalHistory(profile.getMedicalHistory());
        return dto;
    }

    public PatientProfile fromDto(PatientProfileDTO dto, User user) {
        PatientProfile p = patientProfileRepository.findByUser(user).orElseGet(() -> {
            PatientProfile np = new PatientProfile();
            np.setUser(user);
            return np;
        });
        p.setAddress(dto.getAddress());
        p.setGender(dto.getGender());
        p.setMedicalHistory(dto.getMedicalHistory());
        return p;
    }

    @Transactional
    public PatientProfile updatePatientProfile(User user, PatientProfileDTO dto) {
        PatientProfile p = fromDto(dto, user);
        return patientProfileRepository.save(p);
    }
}
