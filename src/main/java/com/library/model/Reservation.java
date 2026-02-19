package com.library.model;

import java.time.LocalDate;
import java.util.UUID;

public class Reservation {

    private final String reservationId;
    private final String isbn;
    private final Patron patron;
    private final Branch branch;
    private final LocalDate reservationDate;

    public Reservation(String isbn, Patron patron, Branch branch) {

        if (isbn == null || patron == null || branch == null) {
            throw new IllegalArgumentException("Reservation details cannot be null");
        }

        this.reservationId = UUID.randomUUID().toString();
        this.isbn = isbn;
        this.patron = patron;
        this.branch = branch;
        this.reservationDate = LocalDate.now();
    }

    public String getReservationId() {
        return reservationId;
    }

    public String getIsbn() {
        return isbn;
    }

    public Patron getPatron() {
        return patron;
    }

    public Branch getBranch() {
        return branch;
    }

    public LocalDate getReservationDate() {
        return reservationDate;
    }

    @Override
    public String toString() {
        return "Reservation ID: " + reservationId +
                " | ISBN: " + isbn +
                " | Patron: " + patron.getName();
    }
}
