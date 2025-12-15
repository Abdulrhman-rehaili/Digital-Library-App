package com.example.chat;

public class Book <T> {
    private T isbn;
    private T title;
    private T authorName;
    private boolean isAvailable;
    private T pages;
    private T copies;
    private T Boolean;
    private T coverResourceId;
    private T description;
    private T price;

    public Book(T isbn, T title, T authorName, boolean isAvailable, T pages, T copies, T Boolean,T description,T price, T coverResourceId) {
        this.isbn = isbn;
        this.title = title;
        this.authorName = authorName;
        this.isAvailable = isAvailable;
        this.pages = pages;
        this.copies = copies;
        this.Boolean = Boolean;
        this.description = description;
        this.price =price;
        this.coverResourceId = coverResourceId;

    }

    // getters and setters
    public T getIsbn() {
        return isbn;
    }

    public void setIsbn(T isbn) {
        this.isbn = isbn;
    }

    public T getTitle() {
        return title;
    }

    public void setTitle(T title) {
        this.title = title;
    }

    public T getAuthorName() {
        return authorName;
    }

    public void setAuthorName(T authorName) {
        this.authorName = authorName;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    public T getPages() {
        return pages;
    }

    public void setPages(T pages) {
        this.pages = pages;
    }

    public T getCopies() {
        return copies;
    }

    public void setCopies(T copies) {
        this.copies = copies;
    }

    public T getBoolean() {
        return Boolean;
    }

    public void setBoolean(T Boolean) {
        this.Boolean = Boolean;
    }

    public T getDescription() {
        return description;
    }

    public void setDescription(T description) {
        this.description = description;
    }

    public T getCoverResourceId() {
        return coverResourceId;
    }
    public T getPrice() {
        return price;
    }

    public void setPrice(T price) {
        this.price = price;
    }

    public void setCoverResourceId(T coverResourceId) {
        this.coverResourceId = coverResourceId;
    }
}

