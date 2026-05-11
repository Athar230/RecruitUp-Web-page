package com.example.demo.DTO;

public class AuthResponseDto {
    private final String token;
    private final Long userId;
    private final String role;
    private final String name;

    public AuthResponseDto(String token, Long userId, String role, String name) {
        this.token = token;
        this.userId = userId;
        this.role = role;
        this.name = name;
    }

    public String getToken() {
        return token;
    }

    public Long getUserId() {
        return userId;
    }

    public String getRole() {
        return role;
    }

    public String getName() {
        return name;
    }
}
