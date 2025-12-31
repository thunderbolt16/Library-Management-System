package com.library.service;

import com.library.dao.DatabaseManager;
import com.library.model.Book;
import com.library.model.Member;
import com.library.model.User;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

class LibraryServiceTest {

    private LibraryService libraryService;

    @BeforeAll
    static void setupDB() {
        // Use a test DB or reset existing one
        // For simplicity in this env, we rely on the main DB logic but ensure it's init
        DatabaseManager.initializeDatabase();
    }

    @BeforeEach
    void setup() {
        libraryService = new LibraryService();
    }

    @Test
    void testAddAndSearchBook() {
        Book book = new Book("12345", "Test Book", "Test Author", 5);
        libraryService.addBook(book);

        Book retrieved = libraryService.searchBook("12345");
        assertNotNull(retrieved);
        assertEquals("Test Book", retrieved.getTitle());
    }

    @Test
    void testConcurrency() throws InterruptedException {
        // Setup: 1 book with quantity 1
        String isbn = "99999";
        libraryService.addBook(new Book(isbn, "Rare Book", "Author", 1));

        User user1 = new Member(1, "User1", "u1@test.com", "pass");
        User user2 = new Member(2, "User2", "u2@test.com", "pass");

        ExecutorService executor = Executors.newFixedThreadPool(2);

        // Runnable task to borrow book
        Runnable borrowTask = () -> {
            boolean success = libraryService.borrowBook(user1, isbn); // user object doesn't matter much for this logic
                                                                      // check
            System.out.println("Thread " + Thread.currentThread().getId() + " borrow result: " + success);
        };

        // Submit 2 tasks simultaneously
        executor.submit(borrowTask);
        executor.submit(borrowTask);

        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);

        // Verify: Quantity should be 0, not -1
        Book book = libraryService.searchBook(isbn);
        assertEquals(0, book.getQuantity(), "Quantity should not drop below 0");
    }
}
