package com.example.doctor.services;

import com.example.doctor.dtos.AuthResponseDTO;
import com.example.doctor.dtos.LoginDTO;
import com.example.doctor.dtos.RegisterDTO;
import com.example.doctor.entities.Role;
import com.example.doctor.entities.User;
import com.example.doctor.repositories.UserRepository;
import com.example.doctor.security.JwtTokenProvider;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider tokenProvider;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtTokenProvider tokenProvider) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenProvider = tokenProvider;
    }

    @Transactional
    public void register(RegisterDTO dto) {
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException("Email already in use");
        }

        User user = new User();
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        try {
            user.setRole(Role.valueOf(dto.getRole()));
        } catch (Exception e) {
            user.setRole(Role.ROLE_PATIENT);
        }
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setPhone(dto.getPhone());

        userRepository.save(user);
    }

    public AuthResponseDTO login(LoginDTO dto) {
        Optional<User> userOpt = userRepository.findByEmail(dto.getEmail());
        if (userOpt.isEmpty()) {
            throw new IllegalArgumentException("Invalid credentials");
        }
        User user = userOpt.get();
        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Invalid credentials");
        }

        String token = tokenProvider.createToken(user.getId(), user.getEmail(), user.getRole().name());
        return new AuthResponseDTO(token);
    }
}

