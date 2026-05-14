package com.anthony.lab.controller;

import com.anthony.lab.entity.ChatHistory;
import com.anthony.lab.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.List;

@RestController
@CrossOrigin(origins = "*") // For development; refine for production
public class ChatController {

    private final ChatService chatService;

    @Autowired
    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/ai/generate")
    public Map<String, String> generate(@RequestParam(value = "message", defaultValue = "Tell me a joke") String message) {
        try {
            String response = chatService.generateResponse(message);
            return Map.of("generation", response);
        } catch (Exception e) {
            return Map.of("error", "Failed to generate content: " + e.getMessage());
        }
    }

    @GetMapping("/ai/history")
    public List<ChatHistory> getHistory() {
        return chatService.getHistory();
    }
}
