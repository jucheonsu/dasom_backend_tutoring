package com.dasom.backend.dto;

import com.dasom.backend.enums.BookStatus;

public class BookReqDTO {

    private String title;
    private String author;
    private int price;
    private BookStatus status;

    public BookReqDTO() {}

    public BookReqDTO(String title, String author, int price, BookStatus status) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.status = status;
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