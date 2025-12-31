package com.library;

import com.library.dao.DatabaseManager;
import com.library.model.Admin;
import com.library.model.Book;
import com.library.model.Member;
import com.library.model.User;
import com.library.service.AuthenticationService;
import com.library.service.LibraryService;

import java.util.Scanner;

public class Main {
    private static AuthenticationService authService;
    private static LibraryService libraryService;
    private static Scanner scanner;

    public static void main(String[] args) {
        DatabaseManager.initializeDatabase();
        authService = new AuthenticationService();
        libraryService = new LibraryService();
        scanner = new Scanner(System.in);

        // Seed initial admin if not exists (simplified for demo)
        authService.register(new Admin(0, "Admin", "admin@library.com", "admin123"));

        while (true) {
            if (authService.getCurrentUser() == null) {
                showLoginMenu();
            } else {
                if (authService.getCurrentUser().getRole().equals("ADMIN")) {
                    showAdminMenu();
                } else {
                    showMemberMenu();
                }
            }
        }
    }

    private static void showLoginMenu() {
        System.out.println("\n--- Library System ---");
        System.out.println("1. Login");
        System.out.println("2. Register (Member)");
        System.out.println("3. Exit");
        System.out.print("Choose: ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // consume newline

        switch (choice) {
            case 1:
                System.out.print("Email: ");
                String email = scanner.nextLine();
                System.out.print("Password: ");
                String password = scanner.nextLine();
                if (authService.login(email, password)) {
                    System.out.println("Login successful!");
                } else {
                    System.out.println("Invalid credentials.");
                }
                break;
            case 2:
                System.out.print("Name: ");
                String name = scanner.nextLine();
                System.out.print("Email: ");
                String regEmail = scanner.nextLine();
                System.out.print("Password: ");
                String regPass = scanner.nextLine();
                authService.register(new Member(0, name, regEmail, regPass));
                System.out.println("Registered successfully! Please login.");
                break;
            case 3:
                System.exit(0);
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private static void showAdminMenu() {
        System.out.println("\n--- Admin Menu ---");
        System.out.println("1. Add Book");
        System.out.println("2. View All Books");
        System.out.println("3. Logout");
        System.out.print("Choose: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                System.out.print("ISBN: ");
                String isbn = scanner.nextLine();
                System.out.print("Title: ");
                String title = scanner.nextLine();
                System.out.print("Author: ");
                String author = scanner.nextLine();
                System.out.print("Quantity: ");
                int qty = scanner.nextInt();
                libraryService.addBook(new Book(isbn, title, author, qty));
                System.out.println("Book added.");
                break;
            case 2:
                libraryService.getAllBooks().values().forEach(System.out::println);
                break;
            case 3:
                authService.logout();
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private static void showMemberMenu() {
        System.out.println("\n--- Member Menu ---");
        System.out.println("1. Search Book");
        System.out.println("2. Borrow Book");
        System.out.println("3. Logout");
        System.out.print("Choose: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                System.out.print("Enter ISBN: ");
                String isbn = scanner.nextLine();
                Book book = libraryService.searchBook(isbn);
                if (book != null)
                    System.out.println(book);
                else
                    System.out.println("Book not found.");
                break;
            case 2:
                System.out.print("Enter ISBN to borrow: ");
                String borrowIsbn = scanner.nextLine();
                if (libraryService.borrowBook(authService.getCurrentUser(), borrowIsbn)) {
                    System.out.println("Book borrowed successfully!");
                } else {
                    System.out.println("Failed to borrow (Out of stock or invalid ISBN).");
                }
                break;
            case 3:
                authService.logout();
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }
}
