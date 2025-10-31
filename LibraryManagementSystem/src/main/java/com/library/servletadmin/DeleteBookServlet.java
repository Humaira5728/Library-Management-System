package com.library.servletadmin;

import java.io.IOException;
import java.sql.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.library.util.DBUtil;

@WebServlet("/deleteBook")
public class DeleteBookServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String input = request.getParameter("identifier");
        int rowsAffected = 0;

        if (input == null || input.trim().isEmpty()) {
            request.setAttribute("error", " Please enter Book ID, Title, or Subject ID.");
            request.getRequestDispatcher("deleteBook.jsp").forward(request, response);
            return;
        }

        try (Connection conn = DBUtil.getConnection()) {

            conn.setAutoCommit(false); // Start transaction
            int bookId = -1;

            if (input.matches("\\d+")) {
                // Input is numeric: treat as Book ID
                bookId = Integer.parseInt(input);

            } else if (input.matches("[A-Z]{1,2}_\\d+#")) {
                // Input matches subject ID format like JA_5#
                String idPart = input.substring(input.indexOf("_") + 1, input.indexOf("#"));
                bookId = Integer.parseInt(idPart);

            } else {
                // Try to match by exact title
                PreparedStatement ps = conn.prepareStatement("SELECT id FROM books WHERE title = ?");
                ps.setString(1, input.trim());
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    bookId = rs.getInt("id");
                }
            }

            if (bookId != -1) {
                // Step 1: Delete from borrowed_books
                PreparedStatement ps1 = conn.prepareStatement("DELETE FROM borrowed_books WHERE book_id = ?");
                ps1.setInt(1, bookId);
                ps1.executeUpdate();

                // Step 2: Delete from books
                PreparedStatement ps2 = conn.prepareStatement("DELETE FROM books WHERE id = ?");
                ps2.setInt(1, bookId);
                rowsAffected = ps2.executeUpdate();
            }

            conn.commit(); // Commit changes

            if (rowsAffected > 0) {
                request.setAttribute("message", "✅ Book and borrow records deleted successfully!");
            } else {
                request.setAttribute("error", "❌ No book found with that ID, Title, or Subject ID.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "❌ Error: " + e.getMessage());
        }

        request.getRequestDispatcher("deleteBook.jsp").forward(request, response);
    }

    // Optional GET handler
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("deleteBook.jsp").forward(request, response);
    }
}
