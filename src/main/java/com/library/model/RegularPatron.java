package com.library.model;

public class RegularPatron extends Patron {

    public RegularPatron(String patronId, String name, String email) {
        super(patronId, name, email);
    }

    @Override
    public int getBorrowLimit() {
        return 3;
    }
}

