package com.dasom.backend.dto;

import com.dasom.backend.entity.Book;
import com.dasom.backend.enums.BookStatus;

import java.time.LocalDateTime;

public class BookResDTO extends BaseDTO {

    private String title;
    private String author;
    private int price;
    private BookStatus status;

    public BookResDTO() {}

    public BookResDTO(Long id, String title, String author, int price, BookStatus status, LocalDateTime createdAt) {
        super(id, createdAt);
        this.title = title;
        this.author = author;
        this.price = price;
        this.status = status;
    }

    public static BookResDTO from(Book book) {
        return new BookResDTO(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getPrice(),
                book.getStatus(),
                book.getCreatedAt()
        );
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getPrice() { return price; }
    public BookStatus getStatus() { return status; }

    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setPrice(int price) { this.price = price; }
    public void setStatus(BookStatus status) { this.status = status; }
}