package com.example.healthcareclaimportal.controller;

import com.example.healthcareclaimportal.dto.AuthResponse;
import com.example.healthcareclaimportal.dto.LoginRequest;
import com.example.healthcareclaimportal.dto.RegisterRequest;
import com.example.healthcareclaimportal.service.AuthService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.http.MediaType;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

public class AuthControllerTest {

    private MockMvc mockMvc;

    @Mock
    private AuthService authService;

    @InjectMocks
    private AuthController authController;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(authController).build();
    }

    //Test for Register API
    @Test
    void testRegister() throws Exception {
        doNothing().when(authService).register(any(RegisterRequest.class));

        String requestJson = """
            {
              "firstName": "John",
              "lastName": "Doe",
              "email": "john@example.com",
              "firstName": "Richa",
              "lastName": "Avasthi",
              "email": "richa@example.com",
              "mobileNumber": "9876543210",
              "password": "password123",
              "confirmPassword": "password123"
            }
        """;

        mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isOk())
                .andExpect(content().string("User registered successfully"));
    }

    //Test for Login API
    @Test
    void testLogin() throws Exception {
        AuthResponse mockResponse = new AuthResponse("jwt_token_sample", "Bearer");

        when(authService.login(any(LoginRequest.class))).thenReturn(mockResponse);

        String requestJson = """
            {
              "emailOrMobile": "john@example.com",
              "password": "password123"
            }
        """;

        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accessToken").value("jwt_token_sample"))
                .andExpect(jsonPath("$.tokenType").value("Bearer"));
    }

    //Test for Logout API
    @Test
    void testLogout_Success() throws Exception {
        doNothing().when(authService).logout(any(String.class));

        mockMvc.perform(post("/api/auth/logout")
                        .header("Authorization", "Bearer valid_token"))
                .andExpect(status().isOk())
                .andExpect(content().string("Logout successful. Token blacklisted."));
    }
    //Negative Test: Missing header
    @Test
    void testLogout_MissingHeader() throws Exception {
        mockMvc.perform(post("/api/auth/logout"))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Missing or invalid Authorization header"));
    }
}

