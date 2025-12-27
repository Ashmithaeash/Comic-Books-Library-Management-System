package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.repository.BookCategoryRepo;

@Service
public class BookCategoryService {

    @Autowired
    private BookCategoryRepo bookCategoryRepo;

    public BookCategory addCategory(BookCategory category) {
        return bookCategoryRepo.save(category);
    }

    public List<BookCategory> getAllCategories() {
        return bookCategoryRepo.findAll();
    }

    public Optional<BookCategory> getCategoryById(Long id) {
        return bookCategoryRepo.findById(id);
    }

    public BookCategory updateCategory(Long id, BookCategory category) {
        category.setCategoryId(id);
        return bookCategoryRepo.save(category);
    }

    public void deleteCategory(Long id) {
        bookCategoryRepo.deleteById(id);
    }


public Page<BookCategory> getCategoriesWithPagination(int page, int size) {
    Pageable pageable = PageRequest.of(page, size);
    return bookCategoryRepo.findAll(pageable);
}


}

