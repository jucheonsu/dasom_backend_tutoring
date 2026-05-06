package com.dasom.backend.dto;

import com.dasom.backend.entity.Book;
import com.dasom.backend.enums.BookStatus;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Getter
@NoArgsConstructor
@SuperBuilder
public class BookResDTO extends BaseDTO {

    private String title;
    private String author;
    private int price;
    private BookStatus status;

    public static BookResDTO from(Book book) {
        return BookResDTO.builder()
                .id(book.getId())
                .title(book.getTitle())
                .author(book.getAuthor())
                .price(book.getPrice())
                .status(book.getStatus())
                .createdAt(book.getCreatedAt())
                .build();
    }
}