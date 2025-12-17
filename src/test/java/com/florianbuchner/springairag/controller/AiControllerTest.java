package com.florianbuchner.springairag.controller;

import com.florianbuchner.springairag.service.AiService;
import com.florianbuchner.springairag.service.AiService.RagDocument;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.util.AssertionErrors;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
@WebMvcTest(AiController.class)
class AiControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AiService aiService;

    @Test
    void testStore_Success() throws Exception {
        RagDocument rag = new RagDocument("Sample text", "123");
        Mockito.doNothing().when(aiService).store(rag);

        mockMvc.perform(MockMvcRequestBuilders.post("/api/rag/store")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"text\":\"Sample text\",\"id\":\"123\"}")
                        .accept(MediaType.TEXT_PLAIN))
                .andExpect(status().isNoContent());
    }

    @Test
    void testAsk_Success() throws Exception {
        Mockito.when(aiService.ask("Sample question")).thenReturn("Sample answer");

        mockMvc.perform(MockMvcRequestBuilders.get("/api/rag/ask")
                        .param("question", "Sample question")
                        .contentType(MediaType.TEXT_PLAIN)
                        .accept(MediaType.TEXT_PLAIN))
                .andExpect(status().isOk())
                .andExpect(result -> AssertionErrors.assertEquals("Wrong answer", "Sample answer", result.getResponse().getContentAsString()));
    }
}