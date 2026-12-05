
package com.example.finpilot.ai.embedding;

import jakarta.validation.constraints.NotBlank;

public record EmbeddingRequest(
        @NotBlank(message = "Text is required")
        String text
) {}
