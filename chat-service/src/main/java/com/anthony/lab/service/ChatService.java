package com.anthony.lab.service;

import com.anthony.lab.dto.ChatMessageEvent;
import com.anthony.lab.entity.ChatHistory;
import com.anthony.lab.repository.ChatHistoryRepository;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatService {

    private final ChatModel chatModel;
    private final ChatHistoryRepository repository;
    private final EventProducer eventProducer;

    @Autowired
    public ChatService(ChatModel chatModel, ChatHistoryRepository repository, EventProducer eventProducer) {
        this.chatModel = chatModel;
        this.repository = repository;
        this.eventProducer = eventProducer;
    }

    @Cacheable(value = "ai_responses", key = "#message")
    public String generateResponse(String message) {
        String response = chatModel.call(message);
        
        try {
            // Save to Database
            repository.save(new ChatHistory(message, response));
        } catch (Exception e) {
            System.err.println("Failed to save chat history: " + e.getMessage());
        }

        // Publish Events
        eventProducer.sendEvent(new ChatMessageEvent(message, response));
        
        return response;
    }

    public List<ChatHistory> getHistory() {
        return repository.findAll();
    }
}
