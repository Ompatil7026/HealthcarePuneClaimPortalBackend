package com.example.healthcareclaimportal.config;

import com.example.healthcareclaimportal.entity.Role;
import com.example.healthcareclaimportal.repository.RoleRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer {

    private final RoleRepository roleRepository;

    @PostConstruct
    public void init() {
        List<String> roles = List.of("ROLE_ADMIN","ROLE_UPHC","ROLE_HOSPITAL","ROLE_PHARMACIST","ROLE_AMO","ROLE_AUDITOR");
        for (String r : roles) {
            roleRepository.findByName(r).orElseGet(() -> roleRepository.save(new Role(null, r)));
        }
    }
}

