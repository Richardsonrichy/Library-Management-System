package com.library.service;

import com.library.model.*;

import java.util.*;

public class LibraryService {

    private final Map<String, Branch> branches;
    private final Map<String, Patron> patrons;
    private final Map<String, Loan> loans;

    private final ReservationService reservationService;

    public LibraryService() {
        this.branches = new HashMap<>();
        this.patrons = new HashMap<>();
        this.loans = new HashMap<>();
        this.reservationService = new ReservationService();
    }

    // ====================================================
    // Branch Management
    // ====================================================

    public void addBranch(Branch branch) {
        branches.put(branch.getBranchId(), branch);
    }

    public Branch getBranch(String branchId) {
        return branches.get(branchId);
    }

    public Collection<Branch> getAllBranches() {
        return branches.values();
    }

    // ====================================================
    // Patron Management
    // ====================================================

    public void addPatron(Patron patron) {
        patrons.put(patron.getPatronId(), patron);
    }

    public Patron getPatron(String patronId) {
        return patrons.get(patronId);
    }

    public Collection<Patron> getAllPatrons() {
        return patrons.values();
    }

    // ====================================================
    // Checkout Transaction
    // ====================================================

    public Loan checkoutBook(String branchId, String isbn, String patronId) {

        Branch branch = branches.get(branchId);
        Patron patron = patrons.get(patronId);

        if (branch == null) {
            throw new IllegalArgumentException("Branch not found");
        }

        if (patron == null) {
            throw new IllegalArgumentException("Patron not found");
        }

        // Dynamic Borrow Limit (Polymorphism)
        if (patron.getActiveLoans().size() >= patron.getBorrowLimit()) {
            throw new IllegalStateException(
                    "Borrow limit exceeded. Max allowed: "
                            + patron.getBorrowLimit());
        }

        BookCopy copy = branch.findAvailableCopy(isbn);

        if (copy == null) {
            throw new IllegalStateException(
                    "No available copy for ISBN: " + isbn);
        }

        //  Reference Book Protection
        if (!copy.getBook().isBorrowable()) {
            throw new IllegalStateException(
                    "This book is reference-only and cannot be borrowed.");
        }

        // Mark copy as borrowed
        copy.markAsBorrowed();

        // Create Loan
        Loan loan = new Loan(copy, patron, branch);

        // Store globally
        loans.put(loan.getLoanId(), loan);

        // Add to patron
        patron.addLoan(loan);

        return loan;
    }

    // ====================================================
    // Return Transaction
    // ====================================================

    public void returnBook(String loanId) {

        Loan loan = loans.get(loanId);

        if (loan == null) {
            throw new IllegalArgumentException("Loan not found");
        }

        if (loan.isReturned()) {
            throw new IllegalStateException("Book already returned");
        }

        // Mark loan returned
        loan.markAsReturned();

        // Mark book copy available
        loan.getBookCopy().markAsReturned();

        // Remove from patron active loans
        loan.getPatron().returnLoan(loan);

        String isbn = loan.getBookCopy().getBook().getIsbn();
        Branch branch = loan.getBranch();

        //  Delegate to ReservationService
        reservationService.processNextReservation(branch, isbn);
    }

    // ====================================================
    // Reservation
    // ====================================================

    public void reserveBook(String branchId, String isbn, String patronId) {

        Branch branch = branches.get(branchId);
        Patron patron = patrons.get(patronId);

        if (branch == null) {
            throw new IllegalArgumentException("Branch not found");
        }

        if (patron == null) {
            throw new IllegalArgumentException("Patron not found");
        }

        // 🔥 Delegate to ReservationService
        reservationService.createReservation(branch, isbn, patron);
    }

    // ====================================================
    // Reporting
    // ====================================================

    public Collection<Loan> getAllLoans() {
        return loans.values();
    }

    // ====================================================
// SEARCH
// ====================================================

    public List<Book> searchByTitle(String title) {

        List<Book> results = new ArrayList<>();

        for (Branch branch : branches.values()) {
            for (Book book : branch.getAllBooks()) {
                if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                    results.add(book);
                }
            }
        }

        return results;
    }

    public List<Book> searchByAuthor(String author) {

        List<Book> results = new ArrayList<>();

        for (Branch branch : branches.values()) {
            for (Book book : branch.getAllBooks()) {
                if (book.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                    results.add(book);
                }
            }
        }

        return results;
    }
// ====================================================
// ANALYTICS
// ====================================================

    public List<Book> getMostBorrowedBooks() {

        Map<String, Integer> borrowCount = new HashMap<>();
        Map<String, Book> isbnToBook = new HashMap<>();

        for (Loan loan : loans.values()) {

            String isbn = loan.getBookCopy().getBook().getIsbn();
            borrowCount.put(isbn,
                    borrowCount.getOrDefault(isbn, 0) + 1);

            isbnToBook.put(isbn, loan.getBookCopy().getBook());
        }

        return borrowCount.entrySet()
                .stream()
                .sorted((a, b) -> b.getValue() - a.getValue())
                .map(entry -> isbnToBook.get(entry.getKey()))
                .toList();
    }

}
