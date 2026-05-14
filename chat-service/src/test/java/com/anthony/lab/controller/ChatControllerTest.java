package com.anthony.lab.controller;

import com.anthony.lab.entity.ChatHistory;
import com.anthony.lab.service.ChatService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = ChatController.class, properties = {
    "spring.cloud.config.enabled=false",
    "eureka.client.enabled=false",
    "spring.cloud.discovery.enabled=false"
})
public class ChatControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ChatService chatService;

    @Test
    public void testGenerateSuccess() throws Exception {
        when(chatService.generateResponse(anyString())).thenReturn("Mocked AI Response");

        mockMvc.perform(get("/ai/generate?message=Hello"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.generation").value("Mocked AI Response"));

        verify(chatService, times(1)).generateResponse(anyString());
    }

    @Test
    public void testGenerateAiFailure() throws Exception {
        when(chatService.generateResponse(anyString())).thenThrow(new RuntimeException("AI Error"));

        mockMvc.perform(get("/ai/generate?message=Hello"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.error").value("Failed to generate content: AI Error"));
    }
}
