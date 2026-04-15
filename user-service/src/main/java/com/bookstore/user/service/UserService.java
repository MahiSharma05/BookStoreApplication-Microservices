package com.bookstore.user.service;

import com.bookstore.user.dto.LoginRequestDTO;
import com.bookstore.user.dto.UserRequestDTO;
import com.bookstore.user.dto.UserResponseDTO;
import com.bookstore.user.exception.CustomException;
import com.bookstore.user.model.User;
import com.bookstore.user.repository.UserRepository;
import com.bookstore.user.util.JwtUtil;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;
    private final BCryptPasswordEncoder passwordEncoder;

    // ✅ Constructor Injection
    public UserService(UserRepository userRepository,
                       JwtUtil jwtUtil,
                       BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }

    // ===========================
    // ✅ REGISTER USER
    // ===========================
    public UserResponseDTO registerUser(UserRequestDTO dto) {

        // Check if email already exists
        userRepository.findByEmail(dto.getEmail()).ifPresent(u -> {
            throw new CustomException("Email already registered");
        });

        // Convert DTO → Entity
        User user = new User();
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setDob(dto.getDob());
        user.setEmail(dto.getEmail());

        // 🔐 Encrypt Password
        user.setPassword(passwordEncoder.encode(dto.getPassword()));

        // Default role
        user.setRole(dto.getRole() != null ? dto.getRole() : "USER");

        user.setRegisteredDate(LocalDate.now());
        user.setUpdatedDate(LocalDate.now());

        User saved = userRepository.save(user);

        // ✅ Convert to DTO
        UserResponseDTO res = new UserResponseDTO();
        res.setId(saved.getId());
        res.setFirstName(saved.getFirstName());
        res.setLastName(saved.getLastName());
        res.setEmail(saved.getEmail());
        res.setRole(saved.getRole());
        res.setDob(saved.getDob());
        res.setRegisteredDate(saved.getRegisteredDate());

        return res;
    }

    // ===========================
    // LOGIN USER
    // ===========================
    public String login(LoginRequestDTO dto) {

        // Check email
        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new CustomException("Invalid email"));

        // Check encrypted password
        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new CustomException("Invalid password");
        }

        // Generate JWT token
        return jwtUtil.generateToken(user.getEmail(), user.getRole());
    }

}

