package com.dasom.backend.entity;

import com.dasom.backend.enums.BookStatus;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "books")
@Getter
@NoArgsConstructor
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

    @Builder
    public Book(String title, String author, int price, BookStatus status) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.status = status;
    }

    public void update(
            String title,
            String author,
            int price,
            BookStatus status
    ) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.status = status;
    }
}