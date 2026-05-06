package com.dasom.backend.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
@SuperBuilder
public class BaseDTO {

    private Long id;
    private LocalDateTime createdAt;
}