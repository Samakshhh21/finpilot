package com.example.finpilot.ai.rag;

import jakarta.validation.constraints.NotBlank;

public record DocumentRetrievalRequest(
        @NotBlank String question
) {}