package com.library.observer;

import com.library.event.BookAvailableEvent;

public class NotificationService implements BookAvailabilityObserver {

    @Override
    public void onBookAvailable(BookAvailableEvent event) {

        System.out.println("Notification:");
        System.out.println("Book ISBN: " + event.getIsbn()
                + " is now available at Branch "
                + event.getBranchId());

        System.out.println("Notifying Patron: "
                + event.getPatron().getName());
    }
}

