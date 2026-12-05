package com.example.finpilot.ai.rag;

import jakarta.validation.Valid;
import org.springframework.ai.document.Document;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ai/documents")
public class DocumentRetrievalController {

    private final DocumentRetrievalService retrievalService;

    public DocumentRetrievalController(
            DocumentRetrievalService retrievalService) {
        this.retrievalService = retrievalService;
    }

    @PostMapping("/search")
    public List<Map<String, Object>> search(
            @Valid @RequestBody DocumentRetrievalRequest request) {

        List<Document> documents =
                retrievalService.retrieve(request.question());

        return documents.stream()
                .map(document -> Map.<String, Object>of(
                        "content", document.getText(),
                        "metadata", document.getMetadata()
                ))
                .toList();
    }
}