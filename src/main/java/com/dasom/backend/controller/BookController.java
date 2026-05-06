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
    public ResponseEntity<?> getBook(@PathVariable Long id) {

        BookResDTO book = bookService.getBook(id);

        if (book == null) {
            return ResponseEntity.badRequest()
                    .body(new MessageResDTO(
                            "존재하지 않는 도서입니다.",
                            LocalDateTime.now()
                    ));
        }

        return ResponseEntity.ok(book);
    }

    @PostMapping
    public ResponseEntity<MessageResDTO> createBook(@RequestBody BookReqDTO dto) {

        bookService.createBook(dto);

        return ResponseEntity.status(201)
                .body(new MessageResDTO(
                        "도서 등록 완료",
                        LocalDateTime.now()
                ));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MessageResDTO> updateBook(
            @PathVariable Long id,
            @RequestBody BookReqDTO dto
    ) {

        boolean result = bookService.updateBook(id, dto);

        if (!result) {
            return ResponseEntity.badRequest()
                    .body(new MessageResDTO(
                            "존재하지 않는 도서입니다.",
                            LocalDateTime.now()
                    ));
        }

        return ResponseEntity.ok(
                new MessageResDTO(
                        "도서 수정 완료",
                        LocalDateTime.now()
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<MessageResDTO> deleteBook(@PathVariable Long id) {

        boolean result = bookService.deleteBook(id);

        if (!result) {
            return ResponseEntity.badRequest()
                    .body(new MessageResDTO(
                            "존재하지 않는 도서입니다.",
                            LocalDateTime.now()
                    ));
        }

        return ResponseEntity.ok(
                new MessageResDTO(
                        "도서 삭제 완료",
                        LocalDateTime.now()
                )
        );
    }
}