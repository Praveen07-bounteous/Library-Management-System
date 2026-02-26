package com.example.demo.service;


import com.example.demo.dto.BookDTO;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Book;
import com.example.demo.dao.BookRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookService {

    private final BookRepository bookRepository;

    public Book create(BookDTO dto) {
        Book book = new Book();
        book.setBookName(dto.getBookName());
        book.setGenre(dto.getGenre());
        book.setAuthor(dto.getAuthor());

        Book saved = bookRepository.save(book);
        log.info("Book created with id {}", saved.getId());
        return saved;
    }

    public List<Book> getAll() {
        return bookRepository.findAll();
    }

    public Book getById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found"));
    }

    public void delete(Long id) {
        bookRepository.deleteById(id);
    }
}
