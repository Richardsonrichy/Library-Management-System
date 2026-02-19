package com.library.factory;

import com.library.model.*;

public class PatronFactory {

    public static Patron createPatron(PatronType type,
                                      String patronId,
                                      String name,
                                      String email) {

        switch (type) {

            case REGULAR:
                return new RegularPatron(patronId, name, email);

            case PREMIUM:
                return new PremiumPatron(patronId, name, email);

            default:
                throw new IllegalArgumentException("Invalid Patron Type");
        }
    }
}
