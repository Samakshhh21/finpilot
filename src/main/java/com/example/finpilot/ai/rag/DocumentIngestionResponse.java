package com.example.finpilot.ai.rag;

public record DocumentIngestionResponse(
        String documentId,
        String source,
        int chunksIngested,
        String message
) {}