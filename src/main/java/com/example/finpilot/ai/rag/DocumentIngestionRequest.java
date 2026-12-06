package com.example.finpilot.ai.rag;

import jakarta.validation.constraints.NotBlank;

public record DocumentIngestionRequest(
        String documentId,

        @NotBlank
        String content,

        @NotBlank
        String source
) {}