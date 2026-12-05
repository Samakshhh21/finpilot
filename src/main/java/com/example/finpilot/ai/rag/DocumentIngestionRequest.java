
package com.example.finpilot.ai.rag;

import jakarta.validation.constraints.NotBlank;

public record DocumentIngestionRequest(
        @NotBlank String content,
        @NotBlank String source
) {}
