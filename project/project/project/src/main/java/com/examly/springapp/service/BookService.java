package com.examly.springapp.service;

import com.examly.springapp.model.Book;
import com.examly.springapp.repository.BookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    @Autowired
    private BookRepo repo;

    public Book addBook(Book book) {
        return repo.save(book);
    }

    public List<Book> getAllBooks() {
        return repo.findAll();
    }

    public Optional<Book> getBookById(Long id) {
        return repo.findById(id);
    }

    public Book updateBook(Long id, Book book) {
        Book existing = repo.findById(id).orElseThrow();
        existing.setTitle(book.getTitle());
        existing.setAuthor(book.getAuthor());
        existing.setBookCategory(book.getBookCategory());
        return repo.save(existing);
    }

    public List<Book> getBooksByCategoryName(String categoryName) {
        return repo.findByBookCategoryCategoryName(categoryName);
    }

    public Optional<Book> getBookByTitle(String title) {
        return repo.findByTitle(title);
    }
}

