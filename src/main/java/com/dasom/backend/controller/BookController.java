package com.dasom.backend.controller;

import com.dasom.backend.dto.BookReqDTO;
import com.dasom.backend.dto.BookResDTO;
import com.dasom.backend.dto.MessageResDTO;
import com.dasom.backend.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public ResponseEntity<List<BookResDTO>> getBooks() {
        return ResponseEntity.ok(bookService.getBooks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookResDTO> getBook(@PathVariable int id) {
        return ResponseEntity.ok(bookService.getBook(id));
    }

    @PostMapping
    public ResponseEntity<MessageResDTO> createBook(@RequestBody BookReqDTO dto) {
        bookService.createBook(dto);
        return ResponseEntity.status(201)
                .body(new MessageResDTO("도서 등록 완료", LocalDateTime.now()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MessageResDTO> updateBook(
            @PathVariable int id,
            @RequestBody BookReqDTO dto
    ) {
        bookService.updateBook(id, dto);
        return ResponseEntity.ok(new MessageResDTO("도서 수정 완료", LocalDateTime.now()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<MessageResDTO> deleteBook(@PathVariable int id) {
        bookService.deleteBook(id);
        return ResponseEntity.ok(new MessageResDTO("도서 삭제 완료", LocalDateTime.now()));
    }
}
