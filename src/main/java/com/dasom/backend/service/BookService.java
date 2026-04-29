package com.dasom.backend.service;

import com.dasom.backend.dto.BookReqDTO;
import com.dasom.backend.dto.BookResDTO;

import java.util.List;

public interface BookService {
    List<BookResDTO> getBooks();
    BookResDTO getBook(int id);
    void createBook(BookReqDTO dto);
    void updateBook(int id, BookReqDTO dto);
    void deleteBook(int id);
}
