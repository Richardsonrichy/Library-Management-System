package com.library.model;

public class ReferenceBook extends Book {

    public ReferenceBook(String isbn,
                         String title,
                         String author,
                         int publicationYear) {
        super(isbn, title, author, publicationYear);
    }

    @Override
    public boolean isBorrowable() {
        return false;
    }
}
