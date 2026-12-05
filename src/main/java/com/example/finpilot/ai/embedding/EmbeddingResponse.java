
package com.example.finpilot.ai.embedding;

import java.util.List;

public record EmbeddingResponse(
        int dimensions,
        List<Float> sampleValues
) {}
