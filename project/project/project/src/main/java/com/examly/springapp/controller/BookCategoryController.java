package com.examly.springapp.controller;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.service.BookCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/book-categories")
public class BookCategoryController {

    @Autowired
    private BookCategoryService service;

    // CREATE
    @PostMapping
    public ResponseEntity<?> addCategory(@RequestBody(required = false) BookCategory category) {
        if (category == null) {
            return ResponseEntity.badRequest().build();
        }
        return new ResponseEntity<>(service.addCategory(category), HttpStatus.CREATED);
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<BookCategory>> getAllCategories() {
        List<BookCategory> categories = service.getAllCategories();
        if (categories.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(categories);
    }

    // ✅ GET BY ID — THIS FIXES YOUR FAILING TEST
    @GetMapping("/{id}")
    public ResponseEntity<?> getCategoryById(@PathVariable Long id) {
        Optional<BookCategory> category = service.getCategoryById(id);

        if (category.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Book category not found.");
        }

        return ResponseEntity.ok(category.get());
    }
    
    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCategory(
            @PathVariable Long id,
            @RequestBody BookCategory category) {

        Optional<BookCategory> existing = service.getCategoryById(id);
        if (existing.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        BookCategory update = existing.get();
        update.setCategoryName(category.getCategoryName());

        return ResponseEntity.ok(service.addCategory(update));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {

        if (service.getCategoryById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        service.deleteCategory(id);
        return ResponseEntity.noContent().build();
    }


@GetMapping("/page/{page}/{size}")
public ResponseEntity<Page<BookCategory>> getCategoriesWithPagination(
        @PathVariable int page,
        @PathVariable int size) {

    Page<BookCategory> result =
            service.getCategoriesWithPagination(page, size);

    return ResponseEntity.ok(result);
}

}



    