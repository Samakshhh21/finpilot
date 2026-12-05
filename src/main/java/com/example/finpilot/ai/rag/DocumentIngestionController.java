
package com.example.finpilot.ai.rag;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai/documents")
public class DocumentIngestionController {

    private final DocumentIngestionService ingestionService;

    public DocumentIngestionController(
            DocumentIngestionService ingestionService) {
        this.ingestionService = ingestionService;
    }

    @PostMapping("/ingest")
    public String ingest(
            @Valid @RequestBody DocumentIngestionRequest request) {

        int chunks = ingestionService.ingest(
                request.content(),
                request.source()
        );

        return "Successfully ingested " + chunks + " chunks";
    }
}
