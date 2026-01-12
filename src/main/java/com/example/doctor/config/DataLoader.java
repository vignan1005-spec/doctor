package com.example.doctor.config;

import com.example.doctor.entities.Role;
import com.example.doctor.entities.Specialization;
import com.example.doctor.entities.User;
import com.example.doctor.repositories.SpecializationRepository;
import com.example.doctor.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner initData(UserRepository userRepository,
                               SpecializationRepository specializationRepository,
                               PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.count() == 0) {
                User admin = new User();
                admin.setEmail("admin@example.com");
                admin.setPassword(passwordEncoder.encode("adminpass"));
                admin.setFirstName("Admin");
                admin.setLastName("User");
                admin.setRole(Role.ROLE_ADMIN);
                admin.setEnabled(true);
                userRepository.save(admin);
            }

            if (specializationRepository.count() == 0) {
                List.of("Cardiology", "Dermatology", "Pediatrics", "General Medicine").forEach(name -> {
                    Specialization s = new Specialization(name);
                    specializationRepository.save(s);
                });
            }
        };
    }
}

