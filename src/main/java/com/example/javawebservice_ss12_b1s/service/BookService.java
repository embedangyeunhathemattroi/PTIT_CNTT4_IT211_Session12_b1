package com.example.javawebservice_ss12_b1s.service;

import com.example.javawebservice_ss12_b1s.model.entity.Book;
import com.example.javawebservice_ss12_b1s.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository repository;

    public List<Book> getAll() {
        return repository.findAll();
    }

    public Book getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));
    }

    public Book create(Book book) {
        return repository.save(book);
    }

    public Book update(Long id, Book book) {
        return repository.update(id, book);
    }

    public void delete(Long id) {
        repository.delete(id);
    }
}