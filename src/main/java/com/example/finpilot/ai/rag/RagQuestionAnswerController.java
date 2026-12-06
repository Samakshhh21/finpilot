package com.example.finpilot.ai.rag;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai/rag")
public class RagQuestionAnswerController {

    private final RagQuestionAnswerService answerService;

    public RagQuestionAnswerController(
            RagQuestionAnswerService answerService) {
        this.answerService = answerService;
    }

    @PostMapping("/ask")
    public RagAnswerResponse ask(
            @Valid @RequestBody DocumentRetrievalRequest request) {

        return answerService.answer(request.question());
    }
}