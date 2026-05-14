package com.anthony.lab.dto;

import java.io.Serializable;
import java.time.LocalDateTime;

public class ChatMessageEvent implements Serializable {
    private String prompt;
    private String response;
    private String timestamp;

    public ChatMessageEvent() {}

    public ChatMessageEvent(String prompt, String response) {
        this.prompt = prompt;
        this.response = response;
        this.timestamp = LocalDateTime.now().toString();
    }

    // Getters and Setters
    public String getPrompt() { return prompt; }
    public void setPrompt(String prompt) { this.prompt = prompt; }
    public String getResponse() { return response; }
    public void setResponse(String response) { this.response = response; }
    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
}
