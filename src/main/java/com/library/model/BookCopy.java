package com.library.model;

import java.util.UUID;

public class BookCopy {

    private final String copyId;
    private final Book book;
    private boolean available;

    public BookCopy(Book book) {
        this.copyId = UUID.randomUUID().toString();
        this.book = book;
        this.available = true;
    }

    public String getCopyId() {
        return copyId;
    }

    public Book getBook() {
        return book;
    }

    public boolean isAvailable() {
        return available;
    }

    public void markAsBorrowed() {
        if (!available) {
            throw new IllegalStateException("Copy already borrowed");
        }
        this.available = false;
    }

    public void markAsReturned() {
        this.available = true;
    }

    @Override
    public String toString() {
        return "Copy ID: " + copyId + " | " + book.toString();
    }
}
