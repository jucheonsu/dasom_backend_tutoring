package com.dasom.backend.dto;

import java.time.LocalDateTime;

public class MessageResDTO {

    private String message;
    private LocalDateTime createdAt;

    public MessageResDTO() {}

    public MessageResDTO(String message, LocalDateTime createdAt) {
        this.message = message;
        this.createdAt = createdAt;
    }

    public String getMessage() { return message; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setMessage(String message) { this.message = message; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
