package com.florianbuchner.springairag.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class AiController {

    final VectorStore vectorStore;
    final ChatClient chatClient;

    public AiController(VectorStore vectorStore, ChatClient.Builder chatClientBuilder) {
        this.vectorStore = vectorStore;
        this.chatClient = chatClientBuilder.build();
    }

    @PostMapping("load")
    public void load(@RequestBody RagDocument rag) {
        var doc = Document.builder()
                .id(rag.id())
                .text(rag.text())
                .build();
        vectorStore.add(List.of(doc));
    }

    @GetMapping("/ask")
    @ResponseBody
    public String ask(@RequestParam String question) {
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
