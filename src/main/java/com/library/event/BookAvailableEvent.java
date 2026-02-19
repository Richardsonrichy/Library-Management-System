package com.library.event;

import com.library.model.Patron;

public class BookAvailableEvent {

    private final String isbn;
    private final String branchId;
    private final Patron patron;

    public BookAvailableEvent(String isbn,
                              String branchId,
                              Patron patron) {
        this.isbn = isbn;
        this.branchId = branchId;
        this.patron = patron;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getBranchId() {
        return branchId;
    }

    public Patron getPatron() {
        return patron;
    }
}
