package com.library.service;

import com.library.dao.BookDAO;
import com.library.dao.LoanDAO;
import com.library.model.Book;
import com.library.model.Loan;
import com.library.model.User;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class LibraryService {
    private BookDAO bookDAO;
    private LoanDAO loanDAO;
    // Optimization: HashMap for fast lookups. Using ConcurrentHashMap for thread
    // safety on the map itself.
    private Map<String, Book> bookCache;

    public LibraryService() {
        this.bookDAO = new BookDAO();
        this.loanDAO = new LoanDAO();
        this.bookCache = new ConcurrentHashMap<>();
        refreshCache();
    }

    private void refreshCache() {
        try {
            List<Book> books = bookDAO.getAllBooks();
            for (Book book : books) {
                bookCache.put(book.getIsbn(), book);
            }
        } catch (SQLException e) {
            System.err.println("Failed to load books into cache: " + e.getMessage());
        }
    }

    // Thread Safety: Synchronized to prevent race conditions when multiple users
    // borrow the same book
    public synchronized boolean borrowBook(User user, String isbn) {
        Book book = bookCache.get(isbn);
        if (book != null && book.getQuantity() > 0) {
            try {
                // Update DB
                bookDAO.updateBookQuantity(isbn, book.getQuantity() - 1);
                loanDAO.addLoan(new Loan(0, user.getId(), isbn, LocalDate.now().toString(), null));

                // Update Cache
                book.setQuantity(book.getQuantity() - 1);
                return true;
            } catch (SQLException e) {
                System.err.println("Transaction failed: " + e.getMessage());
                return false;
            }
        }
        return false;
    }

    public synchronized void addBook(Book book) {
        try {
            bookDAO.addBook(book);
            bookCache.put(book.getIsbn(), book);
        } catch (SQLException e) {
            System.err.println("Failed to add book: " + e.getMessage());
        }
    }

    public Book searchBook(String isbn) {
        // Optimization: O(1) lookup from HashMap
        return bookCache.get(isbn);
    }

    public Map<String, Book> getAllBooks() {
        return bookCache;
    }
}
