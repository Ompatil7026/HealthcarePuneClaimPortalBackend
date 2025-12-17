package com.example.healthcareclaimportal.service;

import com.example.healthcareclaimportal.constant.ExceptionConstant;
import com.example.healthcareclaimportal.constant.LogConstant;
import com.example.healthcareclaimportal.dto.AuthResponse;
import com.example.healthcareclaimportal.dto.LoginRequest;
import com.example.healthcareclaimportal.dto.RegisterRequest;
import com.example.healthcareclaimportal.entity.Role;
import com.example.healthcareclaimportal.entity.User;
import com.example.healthcareclaimportal.repository.RoleRepository;
import com.example.healthcareclaimportal.repository.UserRepository;
import com.example.healthcareclaimportal.security.JwtBlacklistService;
import com.example.healthcareclaimportal.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Collections;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private final JwtBlacklistService jwtBlacklistService;

    // -------------------- REGISTER --------------------
    @Transactional
    public void register(RegisterRequest req) {
        log.info("Register request for email: {}", req.getEmail());
        log.info(LogConstant.REGISTER_REQUEST, req.getEmail());

        // Password validation
        if (req.getPassword() == null || !req.getPassword().equals(req.getConfirmPassword())) {
            throw new IllegalArgumentException(ExceptionConstant.PASSWORD_MISMATCH);
        }

        // Validation checks
        if (!isValidPassword(req.getPassword())) {
            throw new IllegalArgumentException(ExceptionConstant.INVALID_PASSWORD_FORMAT);
        }

        if (!isValidEmail(req.getEmail())) {
            throw new IllegalArgumentException(ExceptionConstant.INVALID_EMAIL_FORMAT);
        }

        if (!isValidMobile(req.getMobileNumber())) {
            throw new IllegalArgumentException(ExceptionConstant.INVALID_MOBILE_NUMBER);
        }

        // Email or mobile duplication
        if (userRepository.existsByEmail(req.getEmail())) {
            throw new IllegalStateException(ExceptionConstant.EMAIL_ALREADY_EXISTS);
        }

        if (userRepository.existsByMobileNumber(req.getMobileNumber())) {
            throw new IllegalStateException(ExceptionConstant.MOBILE_ALREADY_EXISTS);
        }

        // Role check
        Role role = roleRepository.findByName(req.getRole())
                .orElseThrow(() -> new IllegalArgumentException(ExceptionConstant.ROLE_NOT_FOUND + req.getRole()));

        // Create new user
        User user = User.builder()
                .firstName(req.getFirstName())
                .lastName(req.getLastName())
                .email(req.getEmail())
                .mobileNumber(req.getMobileNumber())
                .passwordHash(passwordEncoder.encode(req.getPassword()))
                .roles(Collections.singleton(role))
                .createdAt(Instant.now())
                .enabled(true)
                .build();

        userRepository.save(user);

        log.info("User registered, id: {}", user.getId());
        log.info(LogConstant.USER_REGISTERED, user.getId());
    }

    // -------------------- LOGIN --------------------
    public AuthResponse login(LoginRequest req) {
        log.info("Login attempt for: {}", req.getEmailOrMobile());
        log.info(LogConstant.LOGIN_ATTEMPT, req.getEmailOrMobile());

        Optional<User> userOpt = userRepository.findByEmail(req.getEmailOrMobile());
        if (userOpt.isEmpty()) {
            userOpt = userRepository.findByMobileNumber(req.getEmailOrMobile());
        }

        User user = userOpt.orElseThrow(() ->
                new IllegalArgumentException(ExceptionConstant.INVALID_CREDENTIALS));

        if (!passwordEncoder.matches(req.getPassword(), user.getPasswordHash())) {
            throw new IllegalArgumentException(ExceptionConstant.INVALID_CREDENTIALS);
        }

        Set<String> roles = user.getRoles()
                .stream()
                .map(Role::getName)
                .collect(Collectors.toSet());

        String token = jwtTokenProvider.createToken(user.getEmail(), roles);

        return new AuthResponse(token, "Bearer");
    }

    // -------------------- LOGOUT --------------------
    public void logout(String token) {
        log.info("Logging out token: {}", token);
        log.info(LogConstant.LOGOUT_TOKEN, token);
        jwtBlacklistService.blacklistToken(token);
    }

    // -------------------- VALIDATION HELPERS --------------------
    private boolean isValidPassword(String password) {
        String regex = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$";
        return password != null && password.matches(regex);
    }

    private boolean isValidEmail(String email) {
        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        return email != null && email.matches(regex);
    }

    private boolean isValidMobile(String mobile) {
        String regex = "^[6-9]\\d{9}$";
        return mobile != null && mobile.matches(regex);
    }
}
