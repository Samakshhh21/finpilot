
package com.example.finpilot.ai.embedding;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/ai/embeddings")
public class EmbeddingController {

    private final EmbeddingService embeddingService;

    public EmbeddingController(EmbeddingService embeddingService) {
        this.embeddingService = embeddingService;
    }

    @PostMapping
    public EmbeddingResponse generate(
            @Valid @RequestBody EmbeddingRequest request) {

        float[] vector =
                embeddingService.generateEmbedding(request.text());

        List<Float> sampleValues = new ArrayList<>();

        for (int i = 0; i < Math.min(8, vector.length); i++) {
            sampleValues.add(vector[i]);
        }
        return new EmbeddingResponse(
                vector.length,
                sampleValues
        );
    }
}
