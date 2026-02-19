package com.library.factory;

import com.library.model.*;

public class BookFactory {

    public static Book createBook(BookType type,
                                  String isbn,
                                  String title,
                                  String author,
                                  int year) {

        switch (type) {

            case STANDARD:
                return new Book(isbn, title, author, year);

            case REFERENCE:
                return new ReferenceBook(isbn, title, author, year);

            default:
                throw new IllegalArgumentException("Invalid Book Type");
        }
    }
}
