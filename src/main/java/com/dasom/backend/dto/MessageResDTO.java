package com.dasom.backend.dto;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class MessageResDTO {

    private String message;
    private LocalDateTime createdAt;
}