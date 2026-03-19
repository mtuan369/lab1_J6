package com.example.lab1.service;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Stream;

@Service("auth")
public class AuthService {
    public Authentication getAuthentication() {
        return SecurityContextHolder.getContext().getAuthentication(); // [cite: 136]
    }

    public String getUsername() {
        return getAuthentication().getName(); // [cite: 138]
    }

    public List<String> getRoles() {
        return getAuthentication().getAuthorities().stream()
                .map(au -> au.getAuthority().replace("ROLE_", "")) // [cite: 144]
                .toList();
    }

    public boolean isAuthenticated() {
        String username = getUsername();
        return username != null && !username.equals("anonymousUser"); // [cite: 148]
    }

    public boolean hasAnyRole(String... roles) {
        List<String> grantedRoles = getRoles();
        return Stream.of(roles).anyMatch(grantedRoles::contains); // [cite: 151]
    }
}