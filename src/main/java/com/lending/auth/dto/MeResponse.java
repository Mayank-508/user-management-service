package com.lending.auth.dto;

public record MeResponse(Long userId, String email, String role, String profileType, String fullName,
                         String department, String designation, Boolean manager, boolean borrowerProfileCreated) {
}
