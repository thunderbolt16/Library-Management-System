package com.library.model;

public class Loan {
    private int id;
    private int userId;
    private String bookIsbn;
    private String loanDate;
    private String returnDate;

    public Loan(int id, int userId, String bookIsbn, String loanDate, String returnDate) {
        this.id = id;
        this.userId = userId;
        this.bookIsbn = bookIsbn;
        this.loanDate = loanDate;
        this.returnDate = returnDate;
    }

    public int getId() {
        return id;
    }

    public int getUserId() {
        return userId;
    }

    public String getBookIsbn() {
        return bookIsbn;
    }

    public String getLoanDate() {
        return loanDate;
    }

    public String getReturnDate() {
        return returnDate;
    }
}
