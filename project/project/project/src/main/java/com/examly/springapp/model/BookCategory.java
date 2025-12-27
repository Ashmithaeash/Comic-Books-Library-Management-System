package com.examly.springapp.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;

@Entity
public class BookCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long categoryId;

    private String categoryName;

    @OneToMany(mappedBy = "bookCategory")
    @JsonIgnore
    private List<Book> books;

    public Long getCategoryId() { 
        return categoryId; 
    }
    public void setCategoryId(Long categoryId) { 
        this.categoryId = categoryId; 
    }

    public String getCategoryName() { 
        return categoryName; 
    }
    public void setCategoryName(String categoryName) { 
        this.categoryName = categoryName; 
    }

    public List<Book> getBooks() { 
        return books; 
    }
    public void setBooks(List<Book> books) { 
        this.books = books; 
    }
}

