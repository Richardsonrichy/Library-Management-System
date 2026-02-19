package com.library.observer;

import com.library.event.BookAvailableEvent;

public interface BookAvailabilityObserver {

    void onBookAvailable(BookAvailableEvent event);
}

