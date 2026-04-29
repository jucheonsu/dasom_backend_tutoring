package com.dasom.backend.service;

import com.dasom.backend.dto.BookReqDTO;
import com.dasom.backend.dto.BookResDTO;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    @Override
    public List<BookResDTO> getBooks() {

        List<BookResDTO> list = new ArrayList<>();

        for (int i = 1; i <= 5; i++) {
            list.add(new BookResDTO(
                    (long) i,
                    "도서" + i,
                    "작가" + i,
                    i * 10000,
                    LocalDateTime.now()
            ));
        }

        return list;
    }

    @Override
    public BookResDTO getBook(int id) {

        return new BookResDTO(
                (long) id,
                "조회된 도서",
                "홍길동",
                15000,
                LocalDateTime.now()
        );
    }

    @Override
    public void createBook(BookReqDTO dto) {
        System.out.println("도서 등록: " + dto.getTitle());
    }

    @Override
    public void updateBook(int id, BookReqDTO dto) {
        System.out.println("도서 수정: id=" + id);
    }

    @Override
    public void deleteBook(int id) {
        System.out.println("도서 삭제: id=" + id);
    }
}
