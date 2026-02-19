package com.library.model;

import java.time.LocalDate;
import java.util.UUID;

public class Loan {

    private final String loanId;
    private final BookCopy bookCopy;
    private final Patron patron;
    private final Branch branch;

    private final LocalDate borrowDate;
    private LocalDate returnDate;

    public Loan(BookCopy bookCopy, Patron patron, Branch branch) {

        if (bookCopy == null || patron == null || branch == null) {
            throw new IllegalArgumentException("Loan details cannot be null");
        }

        this.loanId = UUID.randomUUID().toString();
        this.bookCopy = bookCopy;
        this.patron = patron;
        this.branch = branch;
        this.borrowDate = LocalDate.now();
    }

    // ========================
    // Getters
    // ========================

    public String getLoanId() {
        return loanId;
    }

    public BookCopy getBookCopy() {
        return bookCopy;
    }

    public Patron getPatron() {
        return patron;
    }

    public Branch getBranch() {
        return branch;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public boolean isReturned() {
        return returnDate != null;
    }

    // ========================
    // Business Logic
    // ========================

    public void markAsReturned() {
        if (this.returnDate != null) {
            throw new IllegalStateException("Loan already returned");
        }

        this.returnDate = LocalDate.now();
    }

    @Override
    public String toString() {
        return "Loan ID: " + loanId +
                " | Book: " + bookCopy.getBook().getTitle() +
                " | Patron: " + patron.getName() +
                " | Borrowed: " + borrowDate +
                " | Returned: " + (returnDate != null ? returnDate : "Not yet");
    }
}

