
package com.example.finpilot.ai.rag;

import org.springframework.ai.document.Document;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class DocumentIngestionService {

    private final VectorStore vectorStore;

    private final TokenTextSplitter textSplitter =
            TokenTextSplitter.builder()
                    .withChunkSize(500)
                    .withMinChunkSizeChars(100)
                    .withMinChunkLengthToEmbed(10)
                    .build();

    public DocumentIngestionService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    public DocumentIngestionResponse ingest(
            String documentId,
            String content,
            String source) {

        String resolvedDocumentId = documentId == null
                || documentId.isBlank()
                ? java.util.UUID.randomUUID().toString()
                : documentId;

        Document document = Document.builder()
                .text(content)
                .metadata(Map.of(
                        "documentId", resolvedDocumentId,
                        "source", source,
                        "version", 1
                ))
                .build();

        List<Document> chunks =
                textSplitter.apply(List.of(document));

        vectorStore.add(chunks);

        return new DocumentIngestionResponse(
                resolvedDocumentId,
                source,
                chunks.size(),
                "Document ingested successfully"
        );
    }
}
