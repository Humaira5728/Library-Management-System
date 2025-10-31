package com.library.servlet;

import java.io.IOException;
import java.sql.*;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.library.dao.BorrowedBookDAO;
import com.library.models.BorrowedBook;

@WebServlet("/userReturnBook")
public class UserReturnBookServlet extends HttpServlet {

    // ✅ Show the return books page (GET)
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        // Get borrowed books list for this user
        String username = (String) session.getAttribute("username");
        BorrowedBookDAO dao = new BorrowedBookDAO();
        List<BorrowedBook> borrowedBooks = dao.getBorrowedBooksByUsername(username);

        request.setAttribute("borrowedBooks", borrowedBooks);
        request.getRequestDispatcher("userReturnBook.jsp").forward(request, response);
    }

    // ✅ Handle the book return (POST)
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String bookIdStr = request.getParameter("bookId");
        if (bookIdStr == null || bookIdStr.trim().isEmpty()) {
            request.setAttribute("message", "❌ Invalid Book ID.");
            doGet(request, response); // Show page again
            return;
        }

        int bookId = Integer.parseInt(bookIdStr);

        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/library_db", "root", "humaira@1")) {

            Class.forName("com.mysql.cj.jdbc.Driver");

            // ✅ Remove entry from borrowed_books
            PreparedStatement deleteBorrow = conn.prepareStatement(
                "DELETE FROM borrowed_books WHERE book_id = ?");
            deleteBorrow.setInt(1, bookId);
            int deleted = deleteBorrow.executeUpdate();

            if (deleted > 0) {
                // ✅ Update quantity and status
                PreparedStatement updateQuantity = conn.prepareStatement(
                    "UPDATE books SET quantity = quantity + 1 WHERE id = ?");
                updateQuantity.setInt(1, bookId);
                updateQuantity.executeUpdate();

                PreparedStatement updateStatus = conn.prepareStatement(
                    "UPDATE books SET status = 'available' WHERE id = ? AND quantity > 0");
                updateStatus.setInt(1, bookId);
                updateStatus.executeUpdate();

                request.setAttribute("message", "✅ Book returned successfully!");
            } else {
                request.setAttribute("message", "❌ This book is not borrowed.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("message", "❌ Error: " + e.getMessage());
        }

        // Show updated borrowed book list
        doGet(request, response);
    }
}
