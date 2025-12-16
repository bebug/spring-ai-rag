package com.florianbuchner.springairag.controller;

import com.florianbuchner.springairag.service.AiService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller()
@RequestMapping("/api/rag")
public class AiController {

    final AiService service;

    public AiController(AiService service) {
        this.service = service;
    }

    @PostMapping(value = "/store", consumes = "application/json", produces = "text/plain")
    public ResponseEntity<Void> store(@RequestBody AiService.RagDocument rag) {
        service.store(rag);
        return ResponseEntity.noContent().build();
    }

    @GetMapping(value = "/ask", consumes = "text/plain", produces = "text/plain")
    @ResponseBody
    public String ask(@RequestParam String question) {
        return service.ask(question);
    }
}
