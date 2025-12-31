package com.library.dao;

import com.library.model.Loan;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LoanDAO {

    public void addLoan(Loan loan) throws SQLException {
        String sql = "INSERT INTO loans(user_id, book_isbn, loan_date, return_date) VALUES(?, ?, ?, ?)";
        try (Connection conn = DatabaseManager.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, loan.getUserId());
            pstmt.setString(2, loan.getBookIsbn());
            pstmt.setString(3, loan.getLoanDate());
            pstmt.setString(4, loan.getReturnDate());
            pstmt.executeUpdate();
        }
    }

    // Additional methods for returning books could be added here
}
