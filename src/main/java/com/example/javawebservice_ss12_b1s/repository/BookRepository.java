package com.example.javawebservice_ss12_b1s.repository;

import com.example.javawebservice_ss12_b1s.model.entity.Book;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class BookRepository {

    private final List<Book> books = new ArrayList<>();
    private Long idCounter = 1L;

    public List<Book> findAll() {
        return books;
    }

    public Optional<Book> findById(Long id) {
        return books.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst();
    }

    public Book save(Book book) {
        book.setId(idCounter++);
        books.add(book);
        return book;
    }

    public Book update(Long id, Book updated) {
        Book book = findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        book.setTitle(updated.getTitle());
        book.setAuthor(updated.getAuthor());
        book.setPrice(updated.getPrice());

        return book;
    }

    public void delete(Long id) {
        Book book = findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));
        books.remove(book);
    }
}