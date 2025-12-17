package com.example.healthcareclaimportal.controller;

import com.example.healthcareclaimportal.constant.LogConstant;
import com.example.healthcareclaimportal.constant.RequestUrlConst;
import com.example.healthcareclaimportal.dto.AuthResponse;
import com.example.healthcareclaimportal.dto.LoginRequest;
import com.example.healthcareclaimportal.dto.RegisterRequest;
import com.example.healthcareclaimportal.response.ApiResponse;
import com.example.healthcareclaimportal.service.AuthService;
import com.example.healthcareclaimportal.util.ResponseBuilder;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Authentication", description = "APIs for user registration, login, and logout")
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthController {

    private final AuthService authService;

    // -------------------- REGISTER --------------------
    @PostMapping(RequestUrlConst.REGISTER)
    public ResponseEntity<ApiResponse<?>> register(@RequestBody RegisterRequest req) {
        log.info(LogConstant.REGISTER_ENDPOINT_CALLED, req.getEmail());
        authService.register(req);
        return ResponseEntity.ok(ResponseBuilder.success(null, "User registered successfully"));
    }

    // -------------------- LOGIN --------------------
    @PostMapping(RequestUrlConst.LOGIN)
    public ResponseEntity<ApiResponse<AuthResponse>> login(@RequestBody LoginRequest req) {
        log.info(LogConstant.LOGIN_ENDPOINT_CALLED, req.getEmailOrMobile());
        AuthResponse resp = authService.login(req);
        return ResponseEntity.ok(ResponseBuilder.success(resp, "Login successful"));
    }

    // -------------------- LOGOUT --------------------
    @PostMapping(RequestUrlConst.LOGOUT)
    public ResponseEntity<ApiResponse<?>> logout(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.badRequest()
                    .body(ResponseBuilder.failure("Missing or invalid Authorization header"));
        }

        String token = authHeader.substring(7);
        authService.logout(token);

        return ResponseEntity.ok(ResponseBuilder.success(null, "Logout successful. Token blacklisted."));
    }
}
