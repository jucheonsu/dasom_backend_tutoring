package com.dasom.backend.dto;

public class BookReqDTO {

    private String title;
    private String author;
    private int price;

    public BookReqDTO() {}

    public BookReqDTO(String title, String author, int price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getPrice() { return price; }

    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setPrice(int price) { this.price = price; }
}
