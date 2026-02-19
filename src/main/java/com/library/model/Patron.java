package com.library.model;

import java.util.*;

public abstract class Patron {


    private final String patronId;
    private String name;
    private String email;

    // Active loans (currently borrowed books)
    private final List<Loan> activeLoans;

    // Loan history (all past loans)
    private final List<Loan> loanHistory;

    public Patron(String patronId, String name, String email) {

        if (patronId == null || patronId.isBlank()) {
            throw new IllegalArgumentException("Patron ID cannot be empty");
        }

        this.patronId = patronId;
        this.name = name;
        this.email = email;
        this.activeLoans = new ArrayList<>();
        this.loanHistory = new ArrayList<>();
    }

    // ========================
    // Getters
    // ========================

    public String getPatronId() {
        return patronId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public List<Loan> getActiveLoans() {
        return Collections.unmodifiableList(activeLoans);
    }

    public List<Loan> getLoanHistory() {
        return Collections.unmodifiableList(loanHistory);
    }

    // ========================
    // Loan Management
    // ========================

    public void addLoan(Loan loan) {
        activeLoans.add(loan);
        loanHistory.add(loan);
    }

    public void returnLoan(Loan loan) {
        activeLoans.remove(loan);
    }
    public abstract int getBorrowLimit();

    @Override
    public String toString() {
        return "Patron ID: " + patronId + " | Name: " + name;
    }
}
