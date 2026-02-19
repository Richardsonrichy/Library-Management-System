package com.library.service;

import com.library.model.*;

public class ReservationService {

    public void createReservation(Branch branch,
                                  String isbn,
                                  Patron patron) {

        Reservation reservation =
                new Reservation(isbn, patron, branch);

        branch.addReservation(reservation);

        System.out.println("Reservation Created: "
                + reservation);
    }

    public void processNextReservation(Branch branch,
                                       String isbn) {

        branch.processNextReservation(isbn);
    }
}

