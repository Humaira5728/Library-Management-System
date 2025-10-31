package com.library.dao;

import com.library.models.BorrowedBook;
import com.library.util.DBUtil;

import java.sql.*;
import java.util.*;

public class BorrowedBookDAO {

	public List<BorrowedBook> getAllBorrowedBooks() {
	    List<BorrowedBook> borrowedBooks = new ArrayList<>();

	    String sql = "SELECT bb.id AS borrow_id, bb.student_username, bb.book_id, b.title AS book_title, " +
	                 "bb.issue_date, bb.due_date, bb.returnDate " +
	                 "FROM borrowed_books bb " +
	                 "JOIN books b ON bb.book_id = b.id " +
	                 "ORDER BY bb.student_username ASC, bb.id ASC";

	    try (Connection conn = DBUtil.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql);
	         ResultSet rs = ps.executeQuery()) {

	        // Map to track usernames and assign consistent borrow IDs
	        Map<String, String> userBorrowIds = new LinkedHashMap<>();
	        int userCounter = 1;

	        while (rs.next()) {
	            BorrowedBook book = new BorrowedBook();

	            String username = rs.getString("student_username");
	            String shortName = username.length() >= 3 ? username.substring(0, 3) : username;

	            // If username not seen before, generate and store borrowId
	            if (!userBorrowIds.containsKey(username)) {
	                userBorrowIds.put(username, shortName + "_" + userCounter);
	                userCounter++;
	            }

	            String borrowId = userBorrowIds.get(username);

	            book.setId(rs.getInt("borrow_id"));
	            book.setUsername(username);
	            book.setBorrowId(borrowId);
	            book.setBookId(rs.getInt("book_id"));
	            book.setBookTitle(rs.getString("book_title"));
	            book.setIssueDate(rs.getDate("issue_date"));
	            book.setDueDate(rs.getDate("due_date"));
	            book.setReturnDate(rs.getDate("returnDate"));

	            borrowedBooks.add(book);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return borrowedBooks;
	}







	
	
	
	
	
	public boolean markAsReturned(int bookId) {
	    boolean success = false;
	    try (Connection conn = DBUtil.getConnection()) {
	        // 1. Update book status
	        String updateBookSql = "UPDATE books SET status = 'Available' WHERE id = ?";
	        PreparedStatement updateStmt = conn.prepareStatement(updateBookSql);
	        updateStmt.setInt(1, bookId);
	        updateStmt.executeUpdate();

	        // 2. Update borrowed_books table instead of deleting
	        String updateBorrowSql = "UPDATE borrowed_books SET returnDate = CURDATE() WHERE book_id = ? AND returnDate IS NULL";
	        PreparedStatement updateBorrowStmt = conn.prepareStatement(updateBorrowSql);
	        updateBorrowStmt.setInt(1, bookId);
	        updateBorrowStmt.executeUpdate();

	        success = true;
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return success;
	}

	
	
	
	
	
	
	
	
	public List<BorrowedBook> getAllBorrowedBooksWithStatus() {
	    List<BorrowedBook> list = new ArrayList<>();
	    try (Connection conn = DBUtil.getConnection()) {
	        String sql = "SELECT bb.id, bb.student_username, bb.book_id, b.title, bb.issue_date, bb.returnDate " +
	                     "FROM borrowed_books bb " +
	                     "JOIN books b ON bb.book_id = b.id " +
	                     "WHERE bb.returnDate IS NULL";  // ✅ Only pending (not returned)

	        PreparedStatement ps = conn.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            BorrowedBook book = new BorrowedBook();
	            book.setId(rs.getInt("id"));
	            book.setUsername(rs.getString("student_username"));
	            book.setBookId(rs.getInt("book_id"));
	            book.setBookTitle(rs.getString("title"));
	            book.setIssueDate(rs.getDate("issue_date"));
	            book.setReturnDate(rs.getDate("returnDate"));  // will be NULL
	            list.add(book);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return list;
	}


	
	
	
	
	
    
    
    

	public List<BorrowedBook> getBorrowedBooksByUsername(String username) {
	    List<BorrowedBook> list = new ArrayList<>();

	    try (Connection conn = DriverManager.getConnection(
	            "jdbc:mysql://localhost:3306/library_db", "root", "humaira@1")) {

	        Class.forName("com.mysql.cj.jdbc.Driver");

	        // ✅ Use the correct column name: student_username
	        PreparedStatement ps = conn.prepareStatement(
	            "SELECT id, student_username, book_id, issue_date FROM borrowed_books " +
	            "WHERE student_username = ? AND returnDate IS NULL");
	        ps.setString(1, username);

	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            BorrowedBook b = new BorrowedBook();
	            b.setId(rs.getInt("id"));                      // ✅ ID
	            b.setUsername(rs.getString("student_username")); // ✅ Correct column
	            b.setBookId(rs.getInt("book_id"));
	            b.setIssueDate(rs.getDate("issue_date"));
	            list.add(b);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}



    
    
    
    
    public boolean borrowBook(String username, int bookId) {
        boolean success = false;

        try (Connection conn = DBUtil.getConnection()) {

            // 1. Check if book is available
            String checkSql = "SELECT status FROM books WHERE id = ?";
            PreparedStatement checkStmt = conn.prepareStatement(checkSql);
            checkStmt.setInt(1, bookId);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next() && "Available".equalsIgnoreCase(rs.getString("status"))) {

                // 2. Check if user already has a borrow_id
                String existingIdSql = "SELECT borrow_id FROM borrowed_books WHERE student_username = ? LIMIT 1";
                PreparedStatement existingIdStmt = conn.prepareStatement(existingIdSql);
                existingIdStmt.setString(1, username);
                ResultSet existingIdRs = existingIdStmt.executeQuery();

                String borrowId;

                if (existingIdRs.next() && existingIdRs.getString("borrow_id") != null) {
                    // ✅ Reuse existing borrow_id for the user
                    borrowId = existingIdRs.getString("borrow_id");
                } else {
                    // ✅ Generate new borrow_id for this user
                    String countSql = "SELECT COUNT(DISTINCT borrow_id) FROM borrowed_books WHERE borrow_id IS NOT NULL";
                    Statement countStmt = conn.createStatement();
                    ResultSet countRs = countStmt.executeQuery(countSql);

                    int nextId = 1;
                    if (countRs.next()) {
                        nextId = countRs.getInt(1) + 1; // next unique ID
                    }

                    // prefix = first 3 letters of username or full username if less than 3 letters
                    String prefix = username.length() > 3 ? username.substring(0, 3) : username;
                    borrowId = prefix + "_" + nextId;
                }

                // 3. Update book status
                String updateBookSql = "UPDATE books SET status = 'Borrowed' WHERE id = ?";
                PreparedStatement updateStmt = conn.prepareStatement(updateBookSql);
                updateStmt.setInt(1, bookId);
                updateStmt.executeUpdate();

                // 4. Insert borrowed book with the borrow_id
                String insertSql = "INSERT INTO borrowed_books (borrow_id, student_username, book_id, issue_date, due_date) " +
                        "VALUES (?, ?, ?, CURDATE(), DATE_ADD(CURDATE(), INTERVAL 7 DAY))";
                PreparedStatement insertStmt = conn.prepareStatement(insertSql);
                insertStmt.setString(1, borrowId);
                insertStmt.setString(2, username);
                insertStmt.setInt(3, bookId);

                int rows = insertStmt.executeUpdate();
                success = (rows > 0);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return success;
    }






    
    
    
    
    
    
    public int getBorrowedBookCount() {
        int count = 0;
        try {
            Connection conn = DBUtil.getConnection();
            String sql = "SELECT COUNT(*) FROM borrowed_books";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                count = rs.getInt(1);
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return count;
    }

    
    
    
    	
}