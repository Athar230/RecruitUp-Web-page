package com.example.demo.security;

public record AuthenticatedUser(Long userId, String email, String password, String name, String role) {
    
    public boolean isRecruiter() {
        
        return role.equalsIgnoreCase("recruiter");
    }
}
