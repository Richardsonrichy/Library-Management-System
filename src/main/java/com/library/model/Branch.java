package com.library.model;

import com.library.observer.BookAvailabilityObserver;
import com.library.event.BookAvailableEvent;


import java.util.*;

public class Branch {

    private final String branchId;
    private String branchName;

    // ISBN → List of physical copies
    private final Map<String, List<BookCopy>> inventory;

    // ISBN → Reservation queue (FIFO)
    private final Map<String, Queue<Reservation>> reservations;

    // Observer list
    private final List<BookAvailabilityObserver> observers;

    public Branch(String branchId, String branchName) {

        if (branchId == null || branchId.isBlank()) {
            throw new IllegalArgumentException("Branch ID cannot be empty");
        }

        this.branchId = branchId;
        this.branchName = branchName;
        this.inventory = new HashMap<>();
        this.reservations = new HashMap<>();
        this.observers = new ArrayList<>();
    }

    // ====================================================
    // Getters
    // ====================================================

    public String getBranchId() {
        return branchId;
    }

    public String getBranchName() {
        return branchName;
    }

    public int getTotalCopies(String isbn) {
        return inventory.getOrDefault(isbn, Collections.emptyList()).size();
    }

    public int getAvailableCopies(String isbn) {

        List<BookCopy> copies = inventory.get(isbn);

        if (copies == null) return 0;

        int count = 0;

        for (BookCopy copy : copies) {
            if (copy.isAvailable()) {
                count++;
            }
        }

        return count;
    }

    // ====================================================
    // Inventory Management
    // ====================================================

    public void addBookCopy(BookCopy copy) {

        String isbn = copy.getBook().getIsbn();

        inventory.putIfAbsent(isbn, new ArrayList<>());
        inventory.get(isbn).add(copy);
    }

    public void removeBookCopy(BookCopy copy) {

        String isbn = copy.getBook().getIsbn();

        List<BookCopy> copies = inventory.get(isbn);

        if (copies != null) {
            copies.remove(copy);

            // Optional cleanup if no copies left
            if (copies.isEmpty()) {
                inventory.remove(isbn);
            }
        }
    }

    public BookCopy findAvailableCopy(String isbn) {

        List<BookCopy> copies = inventory.get(isbn);

        if (copies == null) return null;

        for (BookCopy copy : copies) {
            if (copy.isAvailable()) {
                return copy;
            }
        }

        return null;
    }

    // ====================================================
    // Reservation Management
    // ====================================================

    public void addReservation(Reservation reservation) {

        reservations.putIfAbsent(reservation.getIsbn(), new LinkedList<>());
        reservations.get(reservation.getIsbn()).add(reservation);
    }

    private Reservation getNextReservation(String isbn) {

        Queue<Reservation> queue = reservations.get(isbn);

        if (queue == null || queue.isEmpty()) {
            return null;
        }

        return queue.poll(); // FIFO
    }

    public void processNextReservation(String isbn) {

        Reservation reservation = getNextReservation(isbn);

        if (reservation != null) {

            BookAvailableEvent event =
                    new BookAvailableEvent(
                            isbn,
                            branchId,
                            reservation.getPatron()
                    );

            notifyObservers(event);
        }
    }


    // ====================================================
    // Observer Pattern
    // ====================================================

    public void addObserver(BookAvailabilityObserver observer) {
        observers.add(observer);
    }

    private void notifyObservers(BookAvailableEvent event) {

        for (BookAvailabilityObserver observer : observers) {
            observer.onBookAvailable(event);
        }
    }

    public Set<String> getAllIsbns() {
        return inventory.keySet();
    }
    public Collection<Book> getAllBooks() {

        Set<Book> books = new HashSet<>();

        for (List<BookCopy> copies : inventory.values()) {
            for (BookCopy copy : copies) {
                books.add(copy.getBook());
            }
        }

        return books;
    }

    @Override
    public String toString() {
        return "Branch ID: " + branchId + " | Name: " + branchName;
    }
}
