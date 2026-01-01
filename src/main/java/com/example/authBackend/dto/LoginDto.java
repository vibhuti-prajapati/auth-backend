package com.example.authBackend.dto;

public record LoginDto(
        String email,
        String password
) {
    @Override
    public String email() {
        return email;
    }

    @Override
    public String password() {
        return password;
    }
}
