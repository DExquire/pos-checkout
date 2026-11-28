package com.portfolio.pos.dto;

public record AuthResponse(
        String token,
        String username,
        String role
) {}
