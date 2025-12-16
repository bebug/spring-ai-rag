package com.florianbuchner.springairag.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AiService {

    final VectorStore vectorStore;
    final ChatClient chatClient;

    public AiService(VectorStore vectorStore, ChatClient.Builder chatClientBuilder) {
        this.vectorStore = vectorStore;
        this.chatClient = chatClientBuilder.build();
    }

    public void store(RagDocument rag) {
        var doc = Document.builder()
                .id(rag.id())
                .text(rag.text())
                .build();
        vectorStore.add(List.of(doc));
    }

    public String ask(String question) {
        return this.chatClient
                .prompt()
                .advisors(QuestionAnswerAdvisor.builder(vectorStore).build())
                .user(question)
                .call()
                .content();
    }

    public record RagDocument(String text, String id) {
    }
}
