package com.example.user_service.dto;

public record UserRequest(
        String username,
        String email,
        String password,
        String firstName,
        String lastName
) {
}
