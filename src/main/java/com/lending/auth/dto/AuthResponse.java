package com.lending.auth.dto;

public record AuthResponse(String accessToken, String tokenType, String role) {
}
