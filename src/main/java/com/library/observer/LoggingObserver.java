package com.library.observer;

import com.library.event.BookAvailableEvent;

public class LoggingObserver implements BookAvailabilityObserver {

    @Override
    public void onBookAvailable(BookAvailableEvent event) {

        System.out.println("[LOG] Book Available Event:");
        System.out.println("ISBN: " + event.getIsbn());
        System.out.println("Branch: " + event.getBranchId());
        System.out.println("Patron: " + event.getPatron().getName());
    }
}

