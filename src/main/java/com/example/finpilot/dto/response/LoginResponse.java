
package com.example.finpilot.dto.response;

public record LoginResponse(
        String accessToken,
        String tokenType,
        long expiresIn
) {}
