
package com.example.finpilot.dto.response;

import java.time.Instant;

public record RegisterResponse(
        Long userId,
        String name,
        String email,
        Instant createdAt,
        String message
) {}
