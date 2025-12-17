package com.florianbuchner.springairag.service;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@SpringBootTest
class AiServiceTest {

    @Autowired
    private AiService aiService;

    @MockitoBean
    private VectorStore vectorStore;

    @Test
    void testStore_Success() {
        AiService.RagDocument ragDocument = new AiService.RagDocument("Sample text for testing", "doc123");

        aiService.store(ragDocument);

        Mockito.verify(vectorStore, Mockito.times(1)).add(Mockito.argThat(documents -> {
            if (documents.size() != 1) return false;
            Document document = documents.get(0);
            return "doc123".equals(document.getId()) &&
                    "Sample text for testing".equals(document.getText());
        }));
    }
}