package com.library;

import com.library.factory.BookFactory;
import com.library.factory.PatronFactory;
import com.library.model.*;
import com.library.observer.LoggingObserver;
import com.library.observer.NotificationService;
import com.library.service.BranchService;
import com.library.service.LibraryService;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        BranchService branchService = new BranchService();
        LibraryService libraryService = new LibraryService();

        while (true) {

            printMenu();
            System.out.print("Choose option: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1 -> addBranch(branchService, libraryService);
                    case 2 -> addBook(branchService);
                    case 3 -> addPatron(libraryService);
                    case 4 -> checkoutBook(libraryService);
                    case 5 -> returnBook(libraryService);
                    case 6 -> reserveBook(libraryService);
                    case 7 -> transferBook(branchService);
                    case 8 -> viewInventory(libraryService);
                    case 9 -> viewLoans(libraryService);
                    case 10 -> viewPatrons(libraryService);
                    case 11 -> searchByTitle(libraryService);
                    case 12 -> searchByAuthor(libraryService);
                    case 13 -> showAnalytics(libraryService);
                    case 0 -> {
                        System.out.println("Exiting...");
                        return;
                    }
                    default -> System.out.println("Invalid option.");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // =====================================================
    // MENU
    // =====================================================

    private static void printMenu() {
        System.out.println("\n===== LIBRARY SYSTEM =====");
        System.out.println("1. Add Branch");
        System.out.println("2. Add Book to Branch");
        System.out.println("3. Add Patron");
        System.out.println("4. Checkout Book");
        System.out.println("5. Return Book");
        System.out.println("6. Reserve Book");
        System.out.println("7. Transfer Book");
        System.out.println("8. View Branch Inventory");
        System.out.println("9. View All Loans");
        System.out.println("10. View All Patrons");
        System.out.println("11. Search by Title");
        System.out.println("12. Search by Author");
        System.out.println("13. Most Borrowed Books");
        System.out.println("0. Exit");
    }

    // =====================================================
    // OPERATIONS
    // =====================================================

    private static void addBranch(BranchService branchService,
                                  LibraryService libraryService) {

        System.out.print("Branch ID: ");
        String id = scanner.nextLine().toUpperCase();

        System.out.print("Branch Name: ");
        String name = scanner.nextLine();

        Branch branch = new Branch(id, name);

        // Register observers
        branch.addObserver(new NotificationService());
        branch.addObserver(new LoggingObserver());

        branchService.addBranch(branch);
        libraryService.addBranch(branch);

        System.out.println("Branch added successfully.");
    }

    private static void addBook(BranchService branchService) {

        System.out.print("Branch ID: ");
        String branchId = scanner.nextLine().toUpperCase();

        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();

        System.out.print("Title: ");
        String title = scanner.nextLine();

        System.out.print("Author: ");
        String author = scanner.nextLine();

        System.out.print("Year: ");
        int year = Integer.parseInt(scanner.nextLine());

        System.out.print("Type (STANDARD / REFERENCE): ");
        BookType type = BookType.valueOf(scanner.nextLine().toUpperCase());

        Book book = BookFactory.createBook(type, isbn, title, author, year);

        branchService.addBookCopy(branchId, new BookCopy(book));

        System.out.println("Book added successfully.");
    }

    private static void addPatron(LibraryService libraryService) {

        System.out.print("Patron ID: ");
        String id = scanner.nextLine().toUpperCase();

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Type (REGULAR / PREMIUM): ");
        PatronType type = PatronType.valueOf(scanner.nextLine().toUpperCase());

        Patron patron = PatronFactory.createPatron(type, id, name, email);

        libraryService.addPatron(patron);

        System.out.println("Patron added successfully.");
    }

    private static void checkoutBook(LibraryService libraryService) {

        System.out.print("Branch ID: ");
        String branchId = scanner.nextLine().toUpperCase();

        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();

        System.out.print("Patron ID: ");
        String patronId = scanner.nextLine().toUpperCase();

        Loan loan = libraryService.checkoutBook(branchId, isbn, patronId);

        System.out.println("Book checked out successfully.");
        System.out.println("Loan ID: " + loan.getLoanId());
    }

    private static void returnBook(LibraryService libraryService) {

        System.out.print("Loan ID: ");
        String loanId = scanner.nextLine();

        libraryService.returnBook(loanId);

        System.out.println("Book returned successfully.");
    }

    private static void reserveBook(LibraryService libraryService) {

        System.out.print("Branch ID: ");
        String branchId = scanner.nextLine().toUpperCase();

        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();

        System.out.print("Patron ID: ");
        String patronId = scanner.nextLine().toUpperCase();

        libraryService.reserveBook(branchId, isbn, patronId);

        System.out.println("Reservation created.");
    }

    private static void transferBook(BranchService branchService) {

        System.out.print("Source Branch ID: ");
        String source = scanner.nextLine().toUpperCase();

        System.out.print("Target Branch ID: ");
        String target = scanner.nextLine().toUpperCase();

        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();

        branchService.transferBook(source, target, isbn);
    }

    private static void viewInventory(LibraryService libraryService) {

        System.out.print("Branch ID: ");
        String branchId = scanner.nextLine().toUpperCase();

        Branch branch = libraryService.getBranch(branchId);

        if (branch == null) {
            System.out.println("Branch not found.");
            return;
        }

        System.out.println("\nInventory for Branch: "
                + branch.getBranchName());

        for (String isbn : branch.getAllIsbns()) {

            System.out.println("ISBN: " + isbn);
            System.out.println("Total Copies: "
                    + branch.getTotalCopies(isbn));
            System.out.println("Available Copies: "
                    + branch.getAvailableCopies(isbn));
            System.out.println("-----------------------");
        }
    }

    private static void viewLoans(LibraryService libraryService) {

        System.out.println("\nAll Loans:");

        for (Loan loan : libraryService.getAllLoans()) {
            System.out.println(loan);
        }
    }

    private static void viewPatrons(LibraryService libraryService) {

        System.out.println("\nRegistered Patrons:");

        for (Patron patron : libraryService.getAllPatrons()) {

            System.out.println(patron);
            System.out.println("Active Loans: "
                    + patron.getActiveLoans().size());
            System.out.println("-----------------------");
        }
    }

    private static void searchByTitle(LibraryService libraryService) {

        System.out.print("Enter title: ");
        String title = scanner.nextLine();

        List<Book> results = libraryService.searchByTitle(title);

        if (results.isEmpty()) {
            System.out.println("No books found.");
            return;
        }

        results.forEach(System.out::println);
    }

    private static void searchByAuthor(LibraryService libraryService) {

        System.out.print("Enter author: ");
        String author = scanner.nextLine();

        List<Book> results = libraryService.searchByAuthor(author);

        if (results.isEmpty()) {
            System.out.println("No books found.");
            return;
        }

        results.forEach(System.out::println);
    }

    private static void showAnalytics(LibraryService libraryService) {

        List<Book> books = libraryService.getMostBorrowedBooks();

        if (books.isEmpty()) {
            System.out.println("No borrowing data available.");
            return;
        }

        System.out.println("\nMost Borrowed Books:");

        books.forEach(System.out::println);
    }
}
