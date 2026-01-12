package com.example.doctor.controllers;

import com.example.doctor.dtos.DoctorSummaryDTO;
import com.example.doctor.services.DoctorService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @GetMapping
    public ResponseEntity<Page<DoctorSummaryDTO>> search(@RequestParam(required = false) String q,
                                                          @RequestParam(required = false) String specialization,
                                                          @RequestParam(defaultValue = "0") int page,
                                                          @RequestParam(defaultValue = "10") int size) {
        Page<DoctorSummaryDTO> result = doctorService.searchDoctors(q, specialization, page, size);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/test")
    public String test(){
        return "Success";
    }
}

