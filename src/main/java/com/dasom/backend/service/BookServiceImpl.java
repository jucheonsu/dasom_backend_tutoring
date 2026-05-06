package com.dasom.backend.service;

import com.dasom.backend.dto.BookReqDTO;
import com.dasom.backend.dto.BookResDTO;
import com.dasom.backend.entity.Book;
import com.dasom.backend.enums.BookStatus;
import com.dasom.backend.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookResDTO> getBooks() {
        return bookRepository.findAll()
                .stream()
                .map(BookResDTO::from)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public BookResDTO getBook(Long id) {
        return bookRepository.findById(id)
                .map(BookResDTO::from)
                .orElse(null);
    }

    @Override
    public void createBook(BookReqDTO dto) {
        BookStatus status = dto.getStatus() == null
                ? BookStatus.IN_STOCK
                : dto.getStatus();

        Book book = new Book(
                dto.getTitle(),
                dto.getAuthor(),
                dto.getPrice(),
                status
        );

        bookRepository.save(book);
    }

    @Override
    public boolean updateBook(Long id, BookReqDTO dto) {

        Book book = bookRepository.findById(id)
                .orElse(null);

        if (book == null) {
            return false;
        }

        BookStatus status = dto.getStatus() == null
                ? book.getStatus()
                : dto.getStatus();

        book.update(
                dto.getTitle(),
                dto.getAuthor(),
                dto.getPrice(),
                status
        );

        return true;
    }

    @Override
    public boolean deleteBook(Long id) {

        if (!bookRepository.existsById(id)) {
            return false;
        }

        bookRepository.deleteById(id);
        return true;
    }
}