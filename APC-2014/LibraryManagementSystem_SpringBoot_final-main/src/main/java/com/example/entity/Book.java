package com.example.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "BOOKS")  

public class Book{
    @Id  
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="BOOK_ID")
    private Long id;

    @Column(name = "TITLE", nullable = false)
    private String title;

    @Column(name = "AUTHOR_NAME", nullable = false)
    private String author;

    @ManyToOne
    @JoinColumn(name="CATEGORY_ID", nullable = false)
    private Category category;


    public Book() {}

    public Book(String title, String author, Category category) {
        this.title = title;
        this.author = author;
        this.category = category;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return "---Book Details--- \n" +
                "Title: " + title + "\n" +
                "Author: " + author + "\n" +
                "Category: " + (category != null ? category.getName() : "Unknown") + "\n";
    }

}