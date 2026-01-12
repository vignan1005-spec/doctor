package com.example.doctor.services;

import com.example.doctor.dtos.DoctorSummaryDTO;
import com.example.doctor.entities.DoctorProfile;
import com.example.doctor.entities.Specialization;
import com.example.doctor.repositories.DoctorProfileRepository;
import com.example.doctor.repositories.SpecializationRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DoctorService {

    private final DoctorProfileRepository doctorProfileRepository;
    private final SpecializationRepository specializationRepository;

    public DoctorService(DoctorProfileRepository doctorProfileRepository, SpecializationRepository specializationRepository) {
        this.doctorProfileRepository = doctorProfileRepository;
        this.specializationRepository = specializationRepository;
    }

    public Page<DoctorSummaryDTO> searchDoctors(String name, String specialization, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<DoctorProfile> profiles = doctorProfileRepository.searchByNameAndSpecialization(
                name == null ? null : name.toLowerCase(), specialization, pageable);

        List<DoctorSummaryDTO> dtos = profiles.stream().map(this::toSummary).collect(Collectors.toList());
        return new PageImpl<>(dtos, pageable, profiles.getTotalElements());
    }

    private DoctorSummaryDTO toSummary(DoctorProfile p) {
        DoctorSummaryDTO dto = new DoctorSummaryDTO();
        dto.setId(p.getId());
        dto.setFirstName(p.getUser() == null ? null : p.getUser().getFirstName());
        dto.setLastName(p.getUser() == null ? null : p.getUser().getLastName());
        dto.setBio(p.getBio());
        dto.setConsultationFee(p.getConsultationFee());
        return dto;
    }
}

