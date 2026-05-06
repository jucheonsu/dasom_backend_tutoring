package com.dasom.backend.entity;

import com.dasom.backend.enums.BookStatus;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String author;

    @Column(nullable = false)
    private int price;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookStatus status;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public Book() {}

    public Book(String title, String author, int price, BookStatus status) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.status = status;
    }

    public void update(String title, String author, int price, BookStatus status) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.status = status;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getPrice() { return price; }
    public BookStatus getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}