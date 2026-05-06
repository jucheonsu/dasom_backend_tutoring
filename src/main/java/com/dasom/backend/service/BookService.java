package com.dasom.backend.service;

import com.dasom.backend.dto.BookReqDTO;
import com.dasom.backend.dto.BookResDTO;

import java.util.List;

public interface BookService {
    List<BookResDTO> getBooks();
    BookResDTO getBook(Long id);
    void createBook(BookReqDTO dto);
    boolean updateBook(Long id, BookReqDTO dto);
    boolean deleteBook(Long id);
}