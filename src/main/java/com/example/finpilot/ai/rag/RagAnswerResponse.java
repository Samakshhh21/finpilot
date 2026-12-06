package com.example.finpilot.ai.rag;

import java.util.List;

public record RagAnswerResponse(
        String question,
        String answer,
        List<String> sources,
        int retrievedChunks
) {}