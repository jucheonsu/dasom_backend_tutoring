package com.dasom.backend.dto;

import com.dasom.backend.enums.BookStatus;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class BookReqDTO {

    private String title;
    private String author;
    private int price;
    private BookStatus status;
}